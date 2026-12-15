package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IProductoMenuUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProductoMenuRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProductoMenuResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IProductoMenuDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductoMenuController {

    private final IProductoMenuUseCase useCase;
    private final IProductoMenuDtoMapper mapper;

    public ProductoMenuController(IProductoMenuUseCase useCase, IProductoMenuDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoMenuResponseDTO crear(@Valid @RequestBody ProductoMenuRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ProductoMenuResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/categoria/{idCategoria}")
    public List<ProductoMenuResponseDTO> listarDisponiblesPorCategoria(@PathVariable Long idCategoria) {
        return useCase.listarDisponiblesPorCategoria(idCategoria).stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}