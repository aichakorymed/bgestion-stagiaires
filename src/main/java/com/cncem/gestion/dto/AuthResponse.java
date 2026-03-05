// ===== AuthResponse.java =====
package com.cncem.gestion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String login;
    private String role;
    private Integer userId;
    private Boolean actif;
}
