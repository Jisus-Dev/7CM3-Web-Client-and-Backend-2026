package com.ipn.mx.features.productos.controller;

import com.ipn.mx.features.productos.dto.ProductoDTO;
import com.ipn.mx.features.productos.repository.ProductoDAO;
import com.ipn.mx.shared.entities.Producto;

import java.util.List;

public class ProductoController {
    private final ProductoDAO dao = new ProductoDAO();

    public void registrarProducto(ProductoDTO dto) {
        if (dto.getEntidad() != null && dto.getEntidad().getNombreProducto() != null) {
            dao.create(dto);
        }
    }

    public List<ProductoDTO> obtenerTodos() {
        return dao.readAll();
    }

    public ProductoDTO buscarPorId(int id) {
        ProductoDTO busqueda = new ProductoDTO();
        busqueda.setEntidad(new Producto());
        busqueda.getEntidad().setIdProducto(id);
        return dao.read(busqueda);
    }
}