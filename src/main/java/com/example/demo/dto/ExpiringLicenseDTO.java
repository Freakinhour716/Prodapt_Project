package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpiringLicenseDTO {
    private String licenseKey;
    private String softwareName;
    private Integer daysRemaining;
}
