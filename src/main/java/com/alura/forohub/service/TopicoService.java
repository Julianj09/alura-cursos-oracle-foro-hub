package com.alura.forohub.service;

import com.alura.forohub.dto.topico.TopicoRequestDTO;
import com.alura.forohub.dto.topico.TopicoResponseDTO;
import com.alura.forohub.entity.Curso;
import com.alura.forohub.entity.Topico;
import com.alura.forohub.entity.Usuario;
import com.alura.forohub.exception.DuplicateResourceException;
import com.alura.forohub.exception.ResourceNotFoundException;
import com.alura.forohub.repository.CursoRepository;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    public TopicoResponseDTO crearTopico(TopicoRequestDTO dto) {
        if (topicoRepository.existsByTituloAndMensaje(dto.titulo(), dto.mensaje())) {
            throw new DuplicateResourceException("Ya existe un tópico con ese título y mensaje");
        }
        Usuario autor = usuarioRepository.findById(dto.autorId())
                .orElseThrow(() -> new ResourceNotFoundException("Autor no encontrado"));
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        Topico topico = Topico.builder()
                .titulo(dto.titulo())
                .mensaje(dto.mensaje())
                .fechaCreacion(LocalDateTime.now())
                .status("ABIERTO")
                .autor(autor)
                .curso(curso)
                .build();

        topicoRepository.save(topico);
        return toDTO(topico);
    }

    public List<TopicoResponseDTO> listarTopicos() {
        return topicoRepository.findAll().stream().map(this::toDTO).toList();
    }

    public TopicoResponseDTO obtenerTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));
        return toDTO(topico);
    }

    public TopicoResponseDTO actualizarTopico(Long id, TopicoRequestDTO dto) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));
        if (topicoRepository.existsByTituloAndMensaje(dto.titulo(), dto.mensaje())) {
            throw new DuplicateResourceException("Ya existe un tópico con ese título y mensaje");
        }
        topico.setTitulo(dto.titulo());
        topico.setMensaje(dto.mensaje());
        topicoRepository.save(topico);
        return toDTO(topico);
    }

    public void eliminarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));
        topicoRepository.delete(topico);
    }

    private TopicoResponseDTO toDTO(Topico t) {
        return new TopicoResponseDTO(
                t.getId(),
                t.getTitulo(),
                t.getMensaje(),
                t.getFechaCreacion(),
                t.getStatus(),
                t.getAutor().getNombre(),
                t.getCurso().getNombre()
        );
    }
}
