package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IProductoMenuUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IProductoMenuRepositorio;

public class ProductoMenuUseCaseImpl implements IProductoMenuUseCase {

    private final IProductoMenuRepositorio repositorio;

    public ProductoMenuUseCaseImpl(IProductoMenuRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public ProductoMenu crear(ProductoMenu producto) {
        return repositorio.guardar(producto);
    }

    @Override
    public ProductoMenu obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Producto de menú no encontrado con ID: " + id));
    }

    @Override
    public List<ProductoMenu> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public List<ProductoMenu> listarDisponiblesPorCategoria(Long idCategoria) {
        return repositorio.listarDisponiblesPorCategoria(idCategoria);
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}