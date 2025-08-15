package com.alura.forohub.config;

import com.alura.forohub.entity.Perfil;
import com.alura.forohub.repository.PerfilRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    CommandLineRunner initPerfiles(PerfilRepository perfilRepository) {
        return args -> {
            if (perfilRepository.count() == 0) {
                Perfil admin = Perfil.builder().nombre("ROLE_ADMIN").build();
                Perfil user = Perfil.builder().nombre("ROLE_USER").build();
                perfilRepository.saveAll(List.of(admin, user));
            }
        };
    }
}