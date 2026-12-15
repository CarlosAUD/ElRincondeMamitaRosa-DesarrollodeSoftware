package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IPedidoUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.PedidoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.PedidoResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IDetallePedidoDtoMapper;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IPedidoDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final IPedidoUseCase useCase;
    private final IPedidoDtoMapper mapper;
    private final IDetallePedidoDtoMapper detalleMapper;

    public PedidoController(IPedidoUseCase useCase, IPedidoDtoMapper mapper, IDetallePedidoDtoMapper detalleMapper) {
        this.useCase = useCase;
        this.mapper = mapper;
        this.detalleMapper = detalleMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponseDTO crear(@Valid @RequestBody PedidoRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request, detalleMapper)));
    }

    @GetMapping
    public List<PedidoResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/estado/{estado}")
    public List<PedidoResponseDTO> listarPorEstado(@PathVariable String estado) {
        return useCase.listarPorEstado(estado).stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/cliente/{idCliente}")
    public List<PedidoResponseDTO> listarPorCliente(@PathVariable Long idCliente) {
        return useCase.listarPorCliente(idCliente).stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}