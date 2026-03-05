// ===== UtilisateurRepository.java =====
package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.entity.RoleUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByLogin(String login);
    boolean existsByLogin(String login);
    List<Utilisateur> findByRole(RoleUtilisateur role);
    List<Utilisateur> findByActif(Boolean actif);
}