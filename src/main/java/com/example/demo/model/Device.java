package com.example.demo.model;
 
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
 
 
@Entity
@Table(name = "device")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {
    @Id
    @Column(name = "device_id", length = 30, nullable = false)
    private String deviceId;
    @Column(name = "type", length = 30, nullable = false)
    private String type;
    @Column(name = "ip_address", length = 15, nullable = false, unique = true)
    private String ipAddress;
    @Column(name = "location", length = 100)
    private String location;
    @Column(name = "model", length = 50)
    private String model;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private DeviceStatus status = DeviceStatus.ACTIVE;
    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
 
    public enum DeviceStatus {
        ACTIVE,
        OBSOLETE,
        MAINTENANCE,
        DECOMMISSIONED
    }
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private Vendor vendor;


}
 
 