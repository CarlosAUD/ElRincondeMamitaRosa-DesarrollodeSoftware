package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IProveedorUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProveedorRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProveedorResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IProveedorDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final IProveedorUseCase useCase;
    private final IProveedorDtoMapper mapper;

    public ProveedorController(IProveedorUseCase useCase, IProveedorDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProveedorResponseDTO crear(@Valid @RequestBody ProveedorRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ProveedorResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}