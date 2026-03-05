package mx.ipn.escom.web.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Data
@NoArgsConstructor
public class CategoriaDTO implements Serializable{
    private int idCategoria;
    private String nombreCategoria;
    private String descripcionCategoria;
    private Date fechaCreacion;
}
