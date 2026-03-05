package com.ipn.mx.shared.entities;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="categoria")

public class Categoria implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCategoria;

    @Column(name = "nombreCategoria", length = 100, nullable = false, unique = true)
    private String nombreCategoria;

    @Column(name = "descripcionCategoria", length = 255)
    private String descripcionCategoria;

    @Column(name = "create_at")
    private Date create_at;
}