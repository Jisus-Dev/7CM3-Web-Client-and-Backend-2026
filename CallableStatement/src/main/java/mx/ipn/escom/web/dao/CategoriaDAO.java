package mx.ipn.escom.web.dao;

import mx.ipn.escom.web.config.ConexionDB;
import mx.ipn.escom.web.dto.CategoriaDTO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class CategoriaDAO {
    private static final String SP_CREAR = "CALL spCrearCategoria(?, ?, ?)";

    public void crear(CategoriaDTO c) {
        try (Connection conn = ConexionDB.getConnection();
             CallableStatement cs = conn.prepareCall(SP_CREAR)) {

            cs.setString(1, c.getNombreCategoria());
            cs.setString(2, c.getDescripcionCategoria());
            cs.setDate(3, c.getFechaCreacion());

            cs.execute();
            System.out.println("Categoría registrada en BD exitosamente mediante SP.");

        } catch (SQLException e) {
            System.err.println("Error al registrar categoría: " + e.getMessage());
        }
    }
}