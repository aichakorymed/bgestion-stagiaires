package com.cncem.gestion.service;

import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepo;

    // ✅ Injecté depuis SecurityConfig (plus d'import BCrypt direct)
    private final PasswordEncoder passwordEncoder;

    public List<Utilisateur> findAll() {
        return utilisateurRepo.findAll();
    }

    public Utilisateur findById(Integer id) {
        return utilisateurRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + id));
    }

    public Utilisateur findByLogin(String login) {
        return utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + login));
    }

    public Utilisateur save(Utilisateur utilisateur) {
        if (utilisateurRepo.existsByLogin(utilisateur.getLogin())) {
            throw new RuntimeException("Ce login est déjà utilisé : " + utilisateur.getLogin());
        }
        // ✅ Encoder le mot de passe avec BCrypt
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        return utilisateurRepo.save(utilisateur);
    }

    public Utilisateur update(Integer id, Utilisateur utilisateur) {
        Utilisateur existing = findById(id);
        existing.setRole(utilisateur.getRole());
        existing.setActif(utilisateur.getActif());
        // ✅ Changer le mot de passe seulement s'il est fourni
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isBlank()) {
            existing.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }
        return utilisateurRepo.save(existing);
    }

    public void delete(Integer id) {
        utilisateurRepo.deleteById(id);
    }

    public Utilisateur toggleActif(Integer id) {
        Utilisateur u = findById(id);
        u.setActif(!u.getActif());
        return utilisateurRepo.save(u);
    }
}