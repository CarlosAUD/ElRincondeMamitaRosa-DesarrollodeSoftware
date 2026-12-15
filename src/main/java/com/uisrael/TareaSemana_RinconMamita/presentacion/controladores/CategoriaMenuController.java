package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.ICategoriaMenuUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.CategoriaMenuRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.CategoriaMenuResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.ICategoriaMenuDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaMenuController {

    private final ICategoriaMenuUseCase useCase;
    private final ICategoriaMenuDtoMapper mapper;

    public CategoriaMenuController(ICategoriaMenuUseCase useCase, ICategoriaMenuDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaMenuResponseDTO crear(@Valid @RequestBody CategoriaMenuRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<CategoriaMenuResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}