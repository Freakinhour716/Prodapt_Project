package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vendor")
public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vendorId;

    @NotBlank
    @Size(max = 100)
    private String vendorName;

    @Size(max = 200)
    private String contactInfo;

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL)
    private List<License> licenses;

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL)
    private List<Device> devices;
}