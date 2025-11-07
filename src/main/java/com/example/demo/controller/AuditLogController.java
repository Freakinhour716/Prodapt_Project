//// src/main/java/com/example/demo/controller/AuditLogController.java
//package com.example.demo.controller;
//
//import com.example.demo.model.AuditLog;
//import com.example.demo.service.AuditLogService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/audit")
//@CrossOrigin(origins = "*")
//public class AuditLogController {
//
//    @Autowired
//    private AuditLogService auditService;
//
//    // ✅ Fetch all audit logs
//    @GetMapping("/logs")
//    public List<AuditLog> getLogs() {
//        return auditService.getAllLogs();
//    }
//
//    // ✅ Manually add a log (for testing or backend tracking)
//    @PostMapping("/add")
//    public AuditLog addLog(@RequestBody AuditLog log) {
//        auditService.saveLog(log);
//        return log;
//    }
//}
