package com.example.demo.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentDTO {

    private Integer assignmentId;

    private LocalDate assignedOn;
    private LocalDate revokedOn;

    private String deviceId;      // from Device entity
    private String licenseKey;    // from License entity
    private String softwareName;  // from License entity
}
