package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_log")
    private Integer idLog;

    @NotBlank(message = "L'action est obligatoire")
    @Column(name = "action", nullable = false, length = 255)
    private String action;

    @Column(name = "date_action")
    private LocalDateTime dateAction;

    @Column(name = "entite", length = 100)
    private String entite;

    @Column(name = "id_entite")
    private Integer idEntite;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_user", nullable = false)
    @JsonIgnoreProperties({"auditLogs"})
    private Utilisateur utilisateur;

    @PrePersist
    protected void onCreate() {
        if (dateAction == null) dateAction = LocalDateTime.now();
    }
}


