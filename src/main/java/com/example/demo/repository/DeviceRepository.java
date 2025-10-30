package com.example.demo.repository;


import com.example.demo.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device,String > {
    List<Device> findByStatus(String status);
    //List<Device> findByDeviceType(String deviceType);
    //List<Device> findByUser_UserId(Long userId);
    Optional<Device> findById(String id);
}
