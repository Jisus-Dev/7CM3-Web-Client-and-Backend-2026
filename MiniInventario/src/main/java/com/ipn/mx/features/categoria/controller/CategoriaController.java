package com.ipn.mx.features.categoria.controller;

import com.ipn.mx.features.categoria.dto.CategoriaDTO;
import com.ipn.mx.features.categoria.repository.CategoriaDAO;
import com.ipn.mx.shared.entities.Categoria;
import java.util.List;

public class CategoriaController {
    private final CategoriaDAO dao = new CategoriaDAO();

    public void registrarCategoria(CategoriaDTO dto) {
        if (dto.getEntidad().getNombreCategoria() != null) {
            dao.create(dto);
        }
    }

    public List<CategoriaDTO> obtenerTodas() {
        return dao.readAll();
    }

    public CategoriaDTO buscarPorId(int id) {
        Categoria entidadBusqueda = new Categoria();
        entidadBusqueda.setIdCategoria(id);
        CategoriaDTO dtoBusqueda = new CategoriaDTO(entidadBusqueda);

        return dao.read(dtoBusqueda);
    }
}