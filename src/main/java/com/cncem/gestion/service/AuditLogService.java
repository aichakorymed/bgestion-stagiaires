package com.cncem.gestion.service;

import com.cncem.gestion.entity.AuditLog;
import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.repository.AuditLogRepository;
import com.cncem.gestion.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogService {

    private final AuditLogRepository auditRepo;
    private final UtilisateurRepository utilisateurRepo;

    public List<AuditLog> findAll() {
        return auditRepo.findByOrderByDateActionDesc();
    }

    public List<AuditLog> findByUtilisateur(Integer idUser) {
        return auditRepo.findByUtilisateur_IdUser(idUser);
    }

    public AuditLog log(Integer idUser, String action, String entite, Integer idEntite) {
        Utilisateur utilisateur = utilisateurRepo.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        AuditLog log = new AuditLog();
        log.setUtilisateur(utilisateur);
        log.setAction(action);
        log.setEntite(entite);
        log.setIdEntite(idEntite);
        return auditRepo.save(log);
    }
}