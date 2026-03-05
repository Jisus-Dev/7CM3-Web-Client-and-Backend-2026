package mx.ipn.escom.web.dao;

import mx.ipn.escom.web.config.ConexionDB;
import mx.ipn.escom.web.dto.ProductoDTO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class ProductoDAO {
    private static final String SP_CREAR = "CALL spCrearProducto(?, ?, ?, ?, ?, ?)";

    public void crear(ProductoDTO p) {
        try (Connection conn = ConexionDB.getConnection();
             CallableStatement cs = conn.prepareCall(SP_CREAR)) {

            cs.setString(1, p.getNombreProducto());
            cs.setString(2, p.getDescripcionProducto());
            cs.setBigDecimal(3, p.getPrecioProducto());
            cs.setInt(4, p.getExistencia());
            cs.setDate(5, p.getFechaCreacion());
            cs.setInt(6, p.getIdCategoria());

            cs.execute();
            System.out.println("Producto registrado en BD exitosamente mediante SP.");

        } catch (SQLException e) {
            System.err.println("Error al registrar producto: " + e.getMessage());
        }
    }
}