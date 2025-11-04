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
@Table(name = "software_version")
public class SoftwareVersion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer swVersionId;

    @NotBlank
    @Size(max = 100)
    private String versionName;

    @NotNull
    private LocalDate releaseDate;

    @Size(max = 500)
    private String description;

    @OneToMany(mappedBy = "softwareVersion", cascade = CascadeType.ALL)
    private List<DeviceSoftwareVersion> deviceSoftwareVersions;
}