package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.UsuarioResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IUsuarioDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final IUsuarioUseCase useCase;
    private final IUsuarioDtoMapper mapper;

    public UsuarioController(IUsuarioUseCase useCase, IUsuarioDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO crear(@Valid @RequestBody UsuarioRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}