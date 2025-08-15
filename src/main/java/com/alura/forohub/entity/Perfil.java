package com.alura.forohub.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "perfil")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Perfil implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Override
    public String getAuthority() {
        return this.nombre; // Ej: "ROLE_ADMIN"
    }
}