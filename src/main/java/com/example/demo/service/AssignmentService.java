package com.example.demo.service;

import com.example.demo.dto.AssignmentDTO;
import com.example.demo.model.Assignment;
import com.example.demo.model.Device;
import com.example.demo.model.License;
import com.example.demo.repository.AssignmentRepository;
import com.example.demo.repository.DeviceRepository;
import com.example.demo.repository.LicenseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private LicenseRepository licenseRepository;

    // ✅ Create / Save Assignment
    public AssignmentDTO saveAssignment(AssignmentDTO dto) {
        Device device = deviceRepository.findById(dto.getDeviceId())
                .orElseThrow(() -> new RuntimeException("Device not found: " + dto.getDeviceId()));

        License license = licenseRepository.findById(dto.getLicenseKey())
                .orElseThrow(() -> new RuntimeException("License not found: " + dto.getLicenseKey()));

        Assignment assignment = Assignment.builder()
                .assignedOn(dto.getAssignedOn())
                .revokedOn(dto.getRevokedOn())
                .device(device)
                .license(license)
                .build();

        return mapToDTO(assignmentRepository.save(assignment));
    }

    // ✅ Get All Assignments
    public List<AssignmentDTO> getAllAssignments() {
        return assignmentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get Paginated Assignments
    public Page<AssignmentDTO> getAssignmentsPaginated(int page, int size) {
        return assignmentRepository.findAll(PageRequest.of(page, size))
                .map(this::mapToDTO);
    }

    // ✅ Get One by ID
    public AssignmentDTO getAssignmentById(Integer id) {
        return assignmentRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Assignment not found with ID: " + id));
    }

    // ✅ Update Assignment
    public AssignmentDTO updateAssignment(Integer id, AssignmentDTO dto) {
        Assignment existing = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found: " + id));

        Device device = deviceRepository.findById(dto.getDeviceId())
                .orElseThrow(() -> new RuntimeException("Device not found: " + dto.getDeviceId()));

        License license = licenseRepository.findById(dto.getLicenseKey())
                .orElseThrow(() -> new RuntimeException("License not found: " + dto.getLicenseKey()));

        existing.setAssignedOn(dto.getAssignedOn());
        existing.setRevokedOn(dto.getRevokedOn());
        existing.setDevice(device);
        existing.setLicense(license);

        return mapToDTO(assignmentRepository.save(existing));
    }

    // ✅ Delete Assignment
    public void deleteAssignment(Integer id) {
        if (!assignmentRepository.existsById(id)) {
            throw new RuntimeException("Assignment not found: " + id);
        }
        assignmentRepository.deleteById(id);
    }
    
 

//    public long countAssignmentsByLicenseKey(String licenseKey) {
//        // Implement logic to count assignments by license key
//        return assignmentRepository.countByLicenseKey(licenseKey);
//    }

    // ✅ Entity → DTO (Mapper)
    private AssignmentDTO mapToDTO(Assignment a) {
        return AssignmentDTO.builder()
                .assignmentId(a.getAssignmentId())
                .assignedOn(a.getAssignedOn())
                .revokedOn(a.getRevokedOn())
                .deviceId(a.getDevice().getDeviceId())
                .licenseKey(a.getLicense().getLicenseKey())
                .softwareName(a.getLicense().getSoftwareName())
                .build();
    }
}
