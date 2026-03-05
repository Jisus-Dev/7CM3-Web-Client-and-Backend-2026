package mx.ipn.escom.web.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.sql.Date;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ProductoDTO implements Serializable {
    private int idProducto;
    private String nombreProducto;
    private String descripcionProducto;
    private BigDecimal precioProducto;
    private int existencia;
    private Date fechaCreacion;
    private int idCategoria;
}