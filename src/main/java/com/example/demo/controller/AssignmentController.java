package com.example.demo.controller;

import com.example.demo.dto.AssignmentDTO;
import com.example.demo.service.AssignmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // ✅ Create Assignment
    @PostMapping
    public ResponseEntity<AssignmentDTO> createAssignment(@RequestBody AssignmentDTO dto) {
        return ResponseEntity.ok(assignmentService.saveAssignment(dto));
    }

    // ✅ Get All Assignments
    @GetMapping
    public ResponseEntity<List<AssignmentDTO>> getAllAssignments() {
        return ResponseEntity.ok(assignmentService.getAllAssignments());
    }

    // ✅ Get Paginated Assignments
    @GetMapping("/page")
    public ResponseEntity<Page<AssignmentDTO>> getAssignmentsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(assignmentService.getAssignmentsPaginated(page, size));
    }

    // ✅ Get Assignment by ID
    @GetMapping("/{id}")
    public ResponseEntity<AssignmentDTO> getAssignmentById(@PathVariable Integer id) {
        return ResponseEntity.ok(assignmentService.getAssignmentById(id));
    }

    // ✅ Update Assignment
    @PutMapping("/{id}")
    public ResponseEntity<AssignmentDTO> updateAssignment(
            @PathVariable Integer id,
            @RequestBody AssignmentDTO dto) {
        return ResponseEntity.ok(assignmentService.updateAssignment(id, dto));
    }

    // ✅ Delete Assignment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAssignment(@PathVariable Integer id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.ok("Assignment deleted successfully");
    }
    
 // ✅ Get Assignment Count by License Key
//    @GetMapping("/count/{licenseKey}")
//    public ResponseEntity<Long> getAssignmentCountByLicenseKey(@PathVariable String licenseKey) {
//        long count = assignmentService.countAssignmentsByLicenseKey(licenseKey);
//        return ResponseEntity.ok(count);
//    }

}
