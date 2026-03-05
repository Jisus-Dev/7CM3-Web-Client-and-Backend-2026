package mx.ipn.escom.web.main;

import mx.ipn.escom.web.dao.CategoriaDAO;
import mx.ipn.escom.web.dao.ProductoDAO;
import mx.ipn.escom.web.dto.CategoriaDTO;
import mx.ipn.escom.web.dto.ProductoDTO;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Date hoy = Date.valueOf(LocalDate.now());

        // Crear y registrar Categoría
        CategoriaDTO cat = new CategoriaDTO();
        cat.setNombreCategoria("Videojuegos");
        cat.setDescripcionCategoria("Consolas y títulos físicos");
        cat.setFechaCreacion(hoy); // Inyectando la fecha con Lombok

        CategoriaDAO catDao = new CategoriaDAO();
        catDao.crear(cat);

        // Crear y registrar Producto (vinculado a la Categoría con ID 1)
        ProductoDTO prod = new ProductoDTO();
        prod.setNombreProducto("Nintendo Switch OLED");
        prod.setDescripcionProducto("Consola híbrida de 64GB");
        prod.setPrecioProducto(new BigDecimal("16000"));
        prod.setExistencia(10);
        prod.setFechaCreacion(hoy);
        prod.setIdCategoria(1);

        ProductoDAO prodDao = new ProductoDAO();
        prodDao.crear(prod);
    }
}