package com.example.demo.service;

import com.example.demo.dto.ExpiringLicenseDTO;
import com.example.demo.dto.LicenseDTO;
import com.example.demo.model.License;
import com.example.demo.model.Vendor;
import com.example.demo.repository.LicenseRepository;
import com.example.demo.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LicenseService {

    @Autowired
    private LicenseRepository licenseRepository;

    @Autowired
    private VendorRepository vendorRepository;

    // ✅ Create/Save License
    public LicenseDTO saveLicense(LicenseDTO dto) {
        Vendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        License license = License.builder()
                .licenseKey(dto.getLicenseKey())
                .softwareName(dto.getSoftwareName())
                .vendor(vendor)
                .validFrom(dto.getValidFrom())
                .validTo(dto.getValidTo())
                .licenseType(dto.getLicenseType())
                .maxUsage(dto.getMaxUsage() != null ? dto.getMaxUsage() : 0)
                .notes(dto.getNotes())
                .build();

        return mapToDTO(licenseRepository.save(license));
    }

    // ✅ Get All
    public List<LicenseDTO> getAllLicenses() {
        return licenseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get Paginated
    public Page<LicenseDTO> getLicensesPaginated(int page, int size) {
        return licenseRepository.findAll(PageRequest.of(page, size))
                .map(this::mapToDTO);
    }

    // ✅ Get by Key
    public LicenseDTO getLicenseByKey(String licenseKey) {
        return licenseRepository.findById(licenseKey)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("License not found: " + licenseKey));
    }

    // ✅ Update License
    public LicenseDTO updateLicense(String licenseKey, LicenseDTO dto) {
        License existing = licenseRepository.findById(licenseKey)
                .orElseThrow(() -> new RuntimeException("License not found: " + licenseKey));

        Vendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        existing.setSoftwareName(dto.getSoftwareName());
        existing.setVendor(vendor);
        existing.setValidFrom(dto.getValidFrom());
        existing.setValidTo(dto.getValidTo());
        existing.setLicenseType(dto.getLicenseType());
        existing.setMaxUsage(dto.getMaxUsage());
        existing.setNotes(dto.getNotes());

        return mapToDTO(licenseRepository.save(existing));
    }

    // ✅ Delete License
    public void deleteLicense(String licenseKey) {
        if (!licenseRepository.existsById(licenseKey)) {
            throw new RuntimeException("License not found: " + licenseKey);
        }
        licenseRepository.deleteById(licenseKey);
    }
    
    public List<ExpiringLicenseDTO> getExpiringLicenses(int days) {
        LocalDate today = LocalDate.now();
        LocalDate thresholdDate = today.plusDays(days);

        return licenseRepository.findAll().stream()
                .filter(license -> license.getValidTo() != null &&
                        !license.getValidTo().isBefore(today) &&
                        !license.getValidTo().isAfter(thresholdDate))
                .map(license -> {
                    long daysLeft = ChronoUnit.DAYS.between(today, license.getValidTo());
                    return new ExpiringLicenseDTO(
                            license.getLicenseKey(),
                            license.getSoftwareName(),
                            (int) daysLeft
                    );
                })
                .sorted(Comparator.comparingInt(ExpiringLicenseDTO::getDaysRemaining))
                .collect(Collectors.toList());
    }


    // ✅ Entity → DTO
    private LicenseDTO mapToDTO(License license) {
        return LicenseDTO.builder()
                .licenseKey(license.getLicenseKey())
                .softwareName(license.getSoftwareName())
                .vendorId(license.getVendor() != null ? license.getVendor().getVendorId() : null)
                .validFrom(license.getValidFrom())
                .validTo(license.getValidTo())
                .licenseType(license.getLicenseType())
                .maxUsage(license.getMaxUsage())
                .notes(license.getNotes())
                .build();
    }
}
