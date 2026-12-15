package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.ISucursalUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.SucursalRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.SucursalResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.ISucursalDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final ISucursalUseCase useCase;
    private final ISucursalDtoMapper mapper;

    public SucursalController(ISucursalUseCase useCase, ISucursalDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SucursalResponseDTO crear(@Valid @RequestBody SucursalRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<SucursalResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}