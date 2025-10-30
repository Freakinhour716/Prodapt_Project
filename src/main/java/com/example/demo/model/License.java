package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "license")
public class License {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long licenseId;

    @NotBlank
    @Size(max = 100)
    private String licenseKey;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate expiryDate;

    @NotBlank
    @Size(max = 20)
    private String status;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private Vendor vendor;

    @OneToMany(mappedBy = "license", cascade = CascadeType.ALL)
    private List<Assignment> assignments;
}