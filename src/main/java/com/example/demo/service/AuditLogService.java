//// src/main/java/com/example/demo/service/AuditLogService.java
//package com.example.demo.service;
//
//import com.example.demo.model.AuditLog;
//import com.example.demo.repository.AuditLogRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.messaging.simp.SimpMessagingTemplate;
//import org.springframework.stereotype.Service;
//import java.util.List;
//
//@Service
//public class AuditLogService {
//
//    @Autowired
//    private AuditLogRepository repo;
//
//    @Autowired
//    private SimpMessagingTemplate messagingTemplate; // ✅ For WebSocket push
//
//    public List<AuditLog> getAllLogs() {
//        return repo.findAll();
//    }
//
//    public void saveLog(AuditLog log) {
//        repo.save(log);
//        // Push new event to WebSocket subscribers
//        messagingTemplate.convertAndSend("/topic/audit-logs", log);
//    }
//}
