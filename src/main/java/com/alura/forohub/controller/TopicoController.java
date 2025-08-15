package com.alura.forohub.controller;

import com.alura.forohub.dto.topico.TopicoRequestDTO;
import com.alura.forohub.dto.topico.TopicoResponseDTO;
import com.alura.forohub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @PostMapping
    public ResponseEntity<TopicoResponseDTO> crearTopico(@Valid @RequestBody TopicoRequestDTO dto) {
        TopicoResponseDTO creado = topicoService.crearTopico(dto);
        return ResponseEntity.created(URI.create("/topicos/" + creado.id())).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<TopicoResponseDTO>> listarTopicos() {
        return ResponseEntity.ok(topicoService.listarTopicos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> obtenerTopico(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.obtenerTopico(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> actualizarTopico(@PathVariable Long id,
                                                              @Valid @RequestBody TopicoRequestDTO dto) {
        return ResponseEntity.ok(topicoService.actualizarTopico(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}
