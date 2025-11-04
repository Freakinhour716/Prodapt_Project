package com.example.demo.service;
 
import com.example.demo.dto.DeviceDTO;
import com.example.demo.model.Device;
import com.example.demo.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
 
@Service
public class DeviceService {
 
    @Autowired
    private DeviceRepository deviceRepository;
 
    // Save a new device with system-generated createdAt timestamp
    public DeviceDTO saveDevice(DeviceDTO dto) {
        Device device = Device.builder()
                .deviceId(dto.getDeviceId())
                .type(dto.getType())
                .ipAddress(dto.getIpAddress())
                .location(dto.getLocation())
                .model(dto.getModel())
                .status(dto.getStatus())
                .createdAt(LocalDateTime.now())
                .build();
 
        device = deviceRepository.save(device);
        return mapToDTO(device);
    }
 
    // Fetch all devices
    public List<DeviceDTO> getAllDevices() {
        return deviceRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
 
    // Fetch paginated devices
    public Page<DeviceDTO> getDevicesPaginated(int page, int size) {
        return deviceRepository.findAll(PageRequest.of(page, size))
                .map(this::mapToDTO);
    }
 
 // 🔹 Update an existing device
    public DeviceDTO updateDevice(String id, DeviceDTO dto) {
        Optional<Device> optionalDevice = deviceRepository.findById(id);
        if (optionalDevice.isEmpty()) {
            throw new RuntimeException("❌ Device not found with ID: " + id);
        }

        Device existingDevice = optionalDevice.get();

        existingDevice.setType(dto.getType());
        existingDevice.setIpAddress(dto.getIpAddress());
        existingDevice.setLocation(dto.getLocation());
        existingDevice.setModel(dto.getModel());
        existingDevice.setStatus(dto.getStatus());
        existingDevice.setUpdatedAt(LocalDateTime.now());

        Device updatedDevice = deviceRepository.save(existingDevice);
        return mapToDTO(updatedDevice);
    }

    // 🔹 Delete a device
    public void deleteDevice(String id) {
        if (!deviceRepository.existsById(id)) {
            throw new RuntimeException("❌ Cannot delete. Device not found with ID: " + id);
        }
        deviceRepository.deleteById(id);
    }

    
    // Convert entity to DTO (we can choose to exclude createdAt from response)
    private DeviceDTO mapToDTO(Device device) {
        return DeviceDTO.builder()
                .deviceId(device.getDeviceId())
                .type(device.getType())
                .ipAddress(device.getIpAddress())
                .location(device.getLocation())
                .model(device.getModel())
                .status(device.getStatus())
                .build();
    }
}
 