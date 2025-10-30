package com.example.demo.controller;
 
import com.example.demo.dto.DeviceDTO;
import com.example.demo.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/devices")
public class DeviceController {
    @Autowired
    private DeviceService service;
 
    // Engineers, Admins, Auditors can GET devices
    @PreAuthorize("hasAnyRole('ENGINEER', 'ADMIN', 'AUDITOR')")
    @GetMapping
    public List<DeviceDTO> getDevices() {
        return service.getAllDevices();
    }
 
    // Engineers, Admins can POST devices
    @PreAuthorize("hasAnyRole('ENGINEER', 'ADMIN')")
    @PostMapping
    public DeviceDTO createDevice(@RequestBody DeviceDTO deviceDTO) {
        return service.saveDevice(deviceDTO);
    }
 
    // Engineers, Admins, Auditors can GET paginated devices
    @PreAuthorize("hasAnyRole('ENGINEER', 'ADMIN', 'AUDITOR')")
    @GetMapping("/page")
    public Page<DeviceDTO> getDevicesPaginated(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "4") int size
    ) {
        return service.getDevicesPaginated(page, size);
    }
}