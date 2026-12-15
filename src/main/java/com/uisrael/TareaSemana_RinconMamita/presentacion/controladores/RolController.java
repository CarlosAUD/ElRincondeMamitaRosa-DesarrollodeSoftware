package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IRolUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RolRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RolResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IRolDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    private final IRolUseCase useCase;
    private final IRolDtoMapper mapper;

    public RolController(IRolUseCase useCase, IRolDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RolResponseDTO crear(@Valid @RequestBody RolRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<RolResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}