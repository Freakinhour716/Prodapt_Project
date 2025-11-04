package com.example.demo.service;

import com.example.demo.dto.LicenseDTO;
import com.example.demo.model.License;
import com.example.demo.repository.LicenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LicenseService {

    @Autowired
    private LicenseRepository licenseRepository;

    // 🔹 Create or Save a new License
    public LicenseDTO saveLicense(LicenseDTO dto) {
        License license = License.builder()
                .licenseKey(dto.getLicenseKey())
                .softwareName(dto.getSoftwareName())
                .vendor(dto.getVendor())
                .validFrom(dto.getValidFrom())
                .validTo(dto.getValidTo())
                .licenseType(dto.getLicenseType())
                .maxUsage(dto.getMaxUsage() != null ? dto.getMaxUsage() : 0)
                .notes(dto.getNotes())
                .build();

        license = licenseRepository.save(license);
        return mapToDTO(license);
    }

    // 🔹 Get all Licenses
    public List<LicenseDTO> getAllLicenses() {
        return licenseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // 🔹 Get paginated Licenses
    public Page<LicenseDTO> getLicensesPaginated(int page, int size) {
        return licenseRepository.findAll(PageRequest.of(page, size))
                .map(this::mapToDTO);
    }

    // 🔹 Get License by Key
    public LicenseDTO getLicenseByKey(String licenseKey) {
        return licenseRepository.findById(licenseKey)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("License not found with key: " + licenseKey));
    }

    // 🔹 Update License
    public LicenseDTO updateLicense(String licenseKey, LicenseDTO dto) {
        License existing = licenseRepository.findById(licenseKey)
                .orElseThrow(() -> new RuntimeException("License not found with key: " + licenseKey));

        existing.setSoftwareName(dto.getSoftwareName());
        existing.setVendor(dto.getVendor());
        existing.setValidFrom(dto.getValidFrom());
        existing.setValidTo(dto.getValidTo());
        existing.setLicenseType(dto.getLicenseType());
        existing.setMaxUsage(dto.getMaxUsage());
        existing.setNotes(dto.getNotes());

        return mapToDTO(licenseRepository.save(existing));
    }

    // 🔹 Delete License
    public void deleteLicense(String licenseKey) {
        if (!licenseRepository.existsById(licenseKey)) {
            throw new RuntimeException("License not found with key: " + licenseKey);
        }
        licenseRepository.deleteById(licenseKey);
    }

    // 🔹 Convert Entity → DTO
    private LicenseDTO mapToDTO(License license) {
        return LicenseDTO.builder()
                .licenseKey(license.getLicenseKey())
                .softwareName(license.getSoftwareName())
                .vendor(license.getVendor())
                .validFrom(license.getValidFrom())
                .validTo(license.getValidTo())
                .licenseType(license.getLicenseType())
                .maxUsage(license.getMaxUsage())
                .notes(license.getNotes())
                .build();
    }
}
