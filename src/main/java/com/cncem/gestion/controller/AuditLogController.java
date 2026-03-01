package com.cncem.gestion.controller;

import com.cncem.gestion.entity.AuditLog;
import com.cncem.gestion.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditService;

    @GetMapping
    public ResponseEntity<List<AuditLog>> findAll() {
        return ResponseEntity.ok(auditService.findAll());
    }

    @GetMapping("/utilisateur/{idUser}")
    public ResponseEntity<List<AuditLog>> findByUtilisateur(@PathVariable Integer idUser) {
        return ResponseEntity.ok(auditService.findByUtilisateur(idUser));
    }
}
