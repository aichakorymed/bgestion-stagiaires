// ===== UtilisateurController.java (Admin only) =====
package com.cncem.gestion.controller;

import com.cncem.gestion.entity.RoleUtilisateur;
import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/utilisateurs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class UtilisateurController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    // ✅ ADMIN ONLY - Lister tous les utilisateurs
    @GetMapping
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<List<Utilisateur>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateurRepository.findAll());
    }


    // ✅ ADMIN ONLY - Créer un utilisateur
    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<?> createUtilisateur(@RequestBody Utilisateur utilisateur) {
        if (utilisateurRepository.existsByLogin(utilisateur.getLogin())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Login déjà utilisé: " + utilisateur.getLogin()));
        }
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        utilisateur.setActif(true);
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        saved.setMotDePasse("[PROTÉGÉ]");
        return ResponseEntity.ok(saved);
    }

    // ✅ ADMIN ONLY - Modifier un utilisateur
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<?> updateUtilisateur(@PathVariable Integer id, @RequestBody Utilisateur utilisateur) {
        return utilisateurRepository.findById(id).map(existing -> {
            existing.setLogin(utilisateur.getLogin());
            if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isBlank()) {
                existing.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
            }
            existing.setRole(utilisateur.getRole());
            existing.setActif(utilisateur.getActif());
            utilisateurRepository.save(existing);
            existing.setMotDePasse("[PROTÉGÉ]");
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ ADMIN ONLY - Activer/Désactiver un utilisateur
    @PatchMapping("/{id}/toggle-actif")
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<?> toggleActif(@PathVariable Integer id) {
        return utilisateurRepository.findById(id).map(u -> {
            u.setActif(!Boolean.TRUE.equals(u.getActif()));
            utilisateurRepository.save(u);
            return ResponseEntity.ok(Map.of(
                    "message", "Statut modifié",
                    "actif", u.getActif()
            ));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ ADMIN ONLY - Réinitialiser le mot de passe
    @PatchMapping("/{id}/reset-password")
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<?> resetPassword(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return utilisateurRepository.findById(id).map(u -> {
            String newPassword = body.getOrDefault("nouveauMotDePasse", "Cnce@2024");
            u.setMotDePasse(passwordEncoder.encode(newPassword));
            utilisateurRepository.save(u);
            return ResponseEntity.ok(Map.of("message", "Mot de passe réinitialisé"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ ADMIN ONLY - Supprimer un utilisateur
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<?> deleteUtilisateur(@PathVariable Integer id) {
        if (!utilisateurRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        utilisateurRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Utilisateur supprimé"));
    }

    // ✅ ADMIN ONLY - Lister les rôles disponibles
    @GetMapping("/roles")
    @PreAuthorize("hasRole('ADMINISTRATEUR_SYSTEME')")
    public ResponseEntity<RoleUtilisateur[]> getRoles() {
        return ResponseEntity.ok(RoleUtilisateur.values());
    }
    @GetMapping("/encode")
    public String encode(@RequestParam String pwd) {
        return new BCryptPasswordEncoder().encode(pwd);
    }

}