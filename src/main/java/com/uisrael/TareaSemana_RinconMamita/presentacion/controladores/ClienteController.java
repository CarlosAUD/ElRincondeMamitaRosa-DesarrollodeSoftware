package com.uisrael.TareaSemana_RinconMamita.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IClienteUseCase;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ClienteRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ClienteResponseDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores.IClienteDtoMapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final IClienteUseCase useCase;
    private final IClienteDtoMapper mapper;

    public ClienteController(IClienteUseCase useCase, IClienteDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ClienteResponseDTO> listar() {
        return useCase.listar().stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/identificacion/{identificacion}")
    public ClienteResponseDTO buscarPorIdentificacion(@PathVariable String identificacion) {
        return mapper.toResponseDto(useCase.obtenerPorIdentificacion(identificacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}