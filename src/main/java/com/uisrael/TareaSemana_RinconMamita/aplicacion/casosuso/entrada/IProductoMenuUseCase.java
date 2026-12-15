package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;

public interface IProductoMenuUseCase {
    ProductoMenu crear(ProductoMenu producto);
    ProductoMenu obtenerPorId(Long id);
    List<ProductoMenu> listar();
    List<ProductoMenu> listarDisponiblesPorCategoria(Long idCategoria);
    void eliminar(Long id);
}