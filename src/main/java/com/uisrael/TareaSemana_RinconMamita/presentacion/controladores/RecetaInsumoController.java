package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IRecetaInsumoUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RecetaInsumoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RecetaInsumoResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IRecetaInsumoDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/recetas")
public class RecetaInsumoController {

    private final IRecetaInsumoUseCase useCase;
    private final IRecetaInsumoDtoMapper mapper;

    public RecetaInsumoController(IRecetaInsumoUseCase useCase, IRecetaInsumoDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecetaInsumoResponseDTO crear(@Valid @RequestBody RecetaInsumoRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<RecetaInsumoResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}