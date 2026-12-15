package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;

public interface IProductoMenuRepositorio {
    ProductoMenu guardar(ProductoMenu producto);
    Optional<ProductoMenu> buscarPorId(Long id);
    List<ProductoMenu> listarTodos();
    List<ProductoMenu> listarDisponiblesPorCategoria(Long idCategoria);
    void eliminar(Long id);
}