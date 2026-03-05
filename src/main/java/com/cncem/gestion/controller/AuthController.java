package com.cncem.gestion.controller;

import com.cncem.gestion.dto.AuthRequest;
import com.cncem.gestion.dto.AuthResponse;
import com.cncem.gestion.dto.ChangePasswordRequest;
import com.cncem.gestion.entity.Utilisateur;
import com.cncem.gestion.repository.UtilisateurRepository;
import com.cncem.gestion.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getLogin(), request.getMotDePasse())
            );

            Utilisateur utilisateur = utilisateurRepository.findByLogin(request.getLogin())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            String token = jwtService.generateToken(utilisateur);

            return ResponseEntity.ok(AuthResponse.builder()
                    .token(token)
                    .login(utilisateur.getLogin())
                    .role(utilisateur.getRole().name())
                    .userId(utilisateur.getIdUser())
                    .actif(utilisateur.getActif())
                    .build());

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Login ou mot de passe incorrect"));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String login = auth.getName();

        return utilisateurRepository.findByLogin(login)
                .map(u -> ResponseEntity.ok(Map.of(
                        "userId", u.getIdUser(),
                        "login", u.getLogin(),
                        "role", u.getRole().name(),
                        "actif", u.getActif()
                )))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String login = auth.getName();

        Utilisateur utilisateur = utilisateurRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (!passwordEncoder.matches(request.getAncienMotDePasse(), utilisateur.getMotDePasse())) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ancien mot de passe incorrect"));
        }

        utilisateur.setMotDePasse(passwordEncoder.encode(request.getNouveauMotDePasse()));
        utilisateurRepository.save(utilisateur);

        return ResponseEntity.ok(Map.of("message", "Mot de passe modifié avec succès"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // Côté client : supprimer le token du localStorage
        return ResponseEntity.ok(Map.of("message", "Déconnexion réussie"));
    }
}