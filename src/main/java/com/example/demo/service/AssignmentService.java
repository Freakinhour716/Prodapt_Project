package com.example.demo.service;

import com.example.demo.model.Assignment;
import java.util.List;
import java.util.Optional;

public interface AssignmentService {
    Assignment createAssignment(Assignment assignment);
    List<Assignment> getAllAssignments();
    Optional<Assignment> getAssignmentById(Integer id);
    Assignment updateAssignment(Integer id, Assignment updatedAssignment);
    void deleteAssignment(Integer id);
}
