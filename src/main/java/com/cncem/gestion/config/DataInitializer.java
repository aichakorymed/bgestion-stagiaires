package com.cncem.gestion.config;

import com.cncem.gestion.entity.RoleUtilisateur;
import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crée l'admin seulement s'il n'existe pas déjà
        if (!utilisateurRepository.existsByLogin("admin")) {
            Utilisateur admin = new Utilisateur();
            admin.setLogin("admin");
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(RoleUtilisateur.ADMINISTRATEUR_SYSTEME);
            admin.setActif(true);
            utilisateurRepository.save(admin);
            System.out.println("✅ Admin créé : login=admin / motDePasse=admin123");
        }
    }
}