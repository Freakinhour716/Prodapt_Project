package com.example.demo.dto;

import com.example.demo.model.License.LicenseType;
import com.example.demo.model.Vendor;
import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LicenseDTO {
    private String licenseKey;
    private String softwareName;
    private Integer vendorId;
    private LocalDate validFrom;
    private LocalDate validTo;
    private LicenseType licenseType;
    private Integer maxUsage;
    private String notes;
}
