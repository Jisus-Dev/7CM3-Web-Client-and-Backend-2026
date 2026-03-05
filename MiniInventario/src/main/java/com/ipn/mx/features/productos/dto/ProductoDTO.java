package com.ipn.mx.features.productos.dto;

import com.ipn.mx.shared.entities.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO implements Serializable {
    private Producto entidad;
}