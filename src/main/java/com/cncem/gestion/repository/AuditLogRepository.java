package com.cncem.gestion.repository;

import com.cncem.gestion.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {
    List<AuditLog> findByUtilisateur_IdUser(Integer idUser);
    List<AuditLog> findByEntite(String entite);
    List<AuditLog> findByDateActionBetween(LocalDateTime debut, LocalDateTime fin);
    List<AuditLog> findByOrderByDateActionDesc();
}