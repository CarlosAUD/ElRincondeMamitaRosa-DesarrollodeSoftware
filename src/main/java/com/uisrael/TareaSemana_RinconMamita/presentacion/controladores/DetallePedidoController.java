package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IDetallePedidoUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.DetallePedidoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.DetallePedidoResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IDetallePedidoDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalles-pedido")
public class DetallePedidoController {

    private final IDetallePedidoUseCase useCase;
    private final IDetallePedidoDtoMapper mapper;

    public DetallePedidoController(IDetallePedidoUseCase useCase, IDetallePedidoDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DetallePedidoResponseDTO crear(@Valid @RequestBody DetallePedidoRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<DetallePedidoResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}