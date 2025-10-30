package com.example.demo.dto;

import com.example.demo.model.Device.DeviceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for transferring Device data between frontend and backend
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceDTO {
    private String deviceId;
    private String type;
    private String ipAddress;
    private String location;
    private String model;
    private DeviceStatus status;
}
