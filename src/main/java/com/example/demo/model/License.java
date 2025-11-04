package com.example.demo.model;
 
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
 
@Entity
@Table(name = "license")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class License {
 
    @Id
    @Column(name = "license_key", length = 50, nullable = false)
    private String licenseKey;   // Unique alphanumeric key
 
    @Column(name = "software_name", length = 100, nullable = false)
    private String softwareName; // e.g., SolarWinds NMS
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id", referencedColumnName = "vendorId",
                foreignKey = @ForeignKey(name = "fk_license_vendor"))
    private Vendor vendor;       // Foreign key reference
 
    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom; // License start date
 
    @Column(name = "valid_to", nullable = false)
    private LocalDate validTo;   // License expiry date
 
    @Enumerated(EnumType.STRING)
    @Column(name = "license_type", nullable = false)
    private LicenseType licenseType; // Enum: Per Device, Per User, Enterprise
 
    @Column(name = "max_usage", nullable = false)
    @Builder.Default
    private Integer maxUsage = 0; // Max devices/users allowed
 
    @Column(columnDefinition = "TEXT")
    private String notes; // Optional notes or remarks
 
    // Explicit constructor for required fields
    public License(String licenseKey, String softwareName, LocalDate validFrom,
                   LocalDate validTo, LicenseType licenseType) {
        this.licenseKey = licenseKey;
        this.softwareName = softwareName;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.licenseType = licenseType;
    }
 
    // -----------------------------
    // Nested enum (remove 'public')
    // -----------------------------
    public enum LicenseType {
        PER_DEVICE,
        PER_USER,
        ENTERPRISE
    }
}
 
 