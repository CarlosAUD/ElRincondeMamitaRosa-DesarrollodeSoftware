package com.uisrael.TareaSemana_RinconMamita.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.*;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl.*;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.*;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores.*;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.*;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.*;

@Configuration
public class BeanConfig {

    @Bean
    IRolRepositorio rolRepositorio(IRolJpaRepository jpa, IRolJpaMapper mapper) {
        return new RolRepositorioImpl(jpa, mapper);
    }

    @Bean
    IRolUseCase rolUseCase(IRolRepositorio repo) {
        return new RolUseCaseImpl(repo);
    }

    @Bean
    ISucursalRepositorio sucursalRepositorio(ISucursalJpaRepository jpa, ISucursalJpaMapper mapper) {
        return new SucursalRepositorioImpl(jpa, mapper);
    }

    @Bean
    ISucursalUseCase sucursalUseCase(ISucursalRepositorio repo) {
        return new SucursalUseCaseImpl(repo);
    }

    @Bean
    IUsuarioRepositorio usuarioRepositorio(IUsuarioJpaRepository jpa, IUsuarioJpaMapper mapper) {
        return new UsuarioRepositorioImpl(jpa, mapper);
    }

    @Bean
    IUsuarioUseCase usuarioUseCase(IUsuarioRepositorio repo) {
        return new UsuarioUseCaseImpl(repo);
    }

    @Bean
    ICategoriaMenuRepositorio categoriaMenuRepositorio(ICategoriaMenuJpaRepository jpa, ICategoriaMenuJpaMapper mapper) {
        return new CategoriaMenuRepositorioImpl(jpa, mapper);
    }

    @Bean
    ICategoriaMenuUseCase categoriaMenuUseCase(ICategoriaMenuRepositorio repo) {
        return new CategoriaMenuUseCaseImpl(repo);
    }

    @Bean
    IProveedorRepositorio proveedorRepositorio(IProveedorJpaRepository jpa, IProveedorJpaMapper mapper) {
        return new ProveedorRepositorioImpl(jpa, mapper);
    }

    @Bean
    IProveedorUseCase proveedorUseCase(IProveedorRepositorio repo) {
        return new ProveedorUseCaseImpl(repo);
    }

    @Bean
    IProductoMenuRepositorio productoMenuRepositorio(IProductoMenuJpaRepository jpa, IProductoMenuJpaMapper mapper) {
        return new ProductoMenuRepositorioImpl(jpa, mapper);
    }

    @Bean
    IProductoMenuUseCase productoMenuUseCase(IProductoMenuRepositorio repo) {
        return new ProductoMenuUseCaseImpl(repo);
    }

    @Bean
    IInsumoLoteRepositorio insumoLoteRepositorio(IInsumoLoteJpaRepository jpa, IInsumoLoteJpaMapper mapper) {
        return new InsumoLoteRepositorioImpl(jpa, mapper);
    }

    @Bean
    IInsumoLoteUseCase insumoLoteUseCase(IInsumoLoteRepositorio repo) {
        return new InsumoLoteUseCaseImpl(repo);
    }

    @Bean
    IRecetaInsumoRepositorio recetaInsumoRepositorio(IRecetaInsumoJpaRepository jpa, IRecetaInsumoJpaMapper mapper) {
        return new RecetaInsumoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IRecetaInsumoUseCase recetaInsumoUseCase(IRecetaInsumoRepositorio repo) {
        return new RecetaInsumoUseCaseImpl(repo);
    }

    @Bean
    IClienteRepositorio clienteRepositorio(IClienteJpaRepository jpa, IClienteJpaMapper mapper) {
        return new ClienteRepositorioImpl(jpa, mapper);
    }

    @Bean
    IClienteUseCase clienteUseCase(IClienteRepositorio repo) {
        return new ClienteUseCaseImpl(repo);
    }

    @Bean
    IPedidoRepositorio pedidoRepositorio(IPedidoJpaRepository jpa, IPedidoJpaMapper mapper) {
        return new PedidoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IPedidoUseCase pedidoUseCase(IPedidoRepositorio repo) {
        return new PedidoUseCaseImpl(repo);
    }

    @Bean
    IDetallePedidoRepositorio detallePedidoRepositorio(IDetallePedidoJpaRepository jpa, IDetallePedidoJpaMapper mapper) {
        return new DetallePedidoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IDetallePedidoUseCase detallePedidoUseCase(IDetallePedidoRepositorio repo) {
        return new DetallePedidoUseCaseImpl(repo);
    }
}