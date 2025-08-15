package com.alura.forohub.service;

import com.alura.forohub.dto.perfil.PerfilResponseDTO;
import com.alura.forohub.entity.Perfil;
import com.alura.forohub.repository.PerfilRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerfilService {

    private final PerfilRepository perfilRepository;

    public List<PerfilResponseDTO> listarPerfiles() {
        return perfilRepository.findAll().stream()
                .map(p -> new PerfilResponseDTO(p.getId(), p.getNombre()))
                .toList();
    }

    public PerfilResponseDTO crearPerfil(Perfil perfil) {
        Perfil guardado = perfilRepository.save(perfil);
        return new PerfilResponseDTO(guardado.getId(), guardado.getNombre());
    }
}