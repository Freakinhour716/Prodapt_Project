package com.example.demo.controller;

import com.example.demo.dto.LicenseDTO;
import com.example.demo.service.LicenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/licenses")
//@CrossOrigin(origins = "")
public class LicenseController {

    @Autowired
    private LicenseService licenseService;

    // 🔹 Create License
    @PostMapping
    public LicenseDTO createLicense(@RequestBody LicenseDTO licenseDTO) {
        return licenseService.saveLicense(licenseDTO);
    }

    // 🔹 Get All Licenses
    @GetMapping
    public List<LicenseDTO> getAllLicenses() {
        return licenseService.getAllLicenses();
    }

    // 🔹 Get Paginated Licenses
    @GetMapping("/page")
    public Page<LicenseDTO> getPaginatedLicenses(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "5") int size) {
        return licenseService.getLicensesPaginated(page, size);
    }

    // 🔹 Get License by Key
    @GetMapping("/{licenseKey}")
    public LicenseDTO getLicenseByKey(@PathVariable String licenseKey) {
        return licenseService.getLicenseByKey(licenseKey);
    }

    // 🔹 Update License
    @PutMapping("/{licenseKey}")
    public LicenseDTO updateLicense(@PathVariable String licenseKey,
                                    @RequestBody LicenseDTO licenseDTO) {
        return licenseService.updateLicense(licenseKey, licenseDTO);
    }

    // 🔹 Delete License
    @DeleteMapping("/{licenseKey}")
    public String deleteLicense(@PathVariable String licenseKey) {
        licenseService.deleteLicense(licenseKey);
        return "✅ License deleted successfully with key: " + licenseKey;
    }
}
