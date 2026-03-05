package com.ipn.mx.shared.entities;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="producto")
public class Producto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProducto")
    private int idProducto;

    @Column(name = "nombreProducto", length = 100, nullable = false, unique = true)
    private String nombreProducto;

    @Column(name = "descripcionProducto", length = 255)
    private String descripcionProducto;

    @Column(name = "precioProducto", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioProducto;

    @Column(name = "existencia", nullable = false)
    private int existencia;

    @Column(name = "create_at")
    private Date create_at;

    @ManyToOne
    @JoinColumn(name = "idCategoria", nullable = false)
    private Categoria categoria;
}