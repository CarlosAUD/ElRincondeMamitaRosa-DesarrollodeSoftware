package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IInsumoLoteUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.InsumoLoteRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.InsumoLoteResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IInsumoLoteDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/insumos")
public class InsumoLoteController {

    private final IInsumoLoteUseCase useCase;
    private final IInsumoLoteDtoMapper mapper;

    public InsumoLoteController(IInsumoLoteUseCase useCase, IInsumoLoteDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InsumoLoteResponseDTO crear(@Valid @RequestBody InsumoLoteRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<InsumoLoteResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/stock-bajo")
    public List<InsumoLoteResponseDTO> listarStockBajo() {
        return useCase.listarInsumosConStockBajo().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}