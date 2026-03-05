package com.ipn.mx;

import com.ipn.mx.features.categoria.controller.CategoriaController;
import com.ipn.mx.features.categoria.dto.CategoriaDTO;
import com.ipn.mx.features.productos.controller.ProductoController;
import com.ipn.mx.features.productos.dto.ProductoDTO;
import com.ipn.mx.shared.entities.Categoria;
import com.ipn.mx.shared.entities.Producto;
import com.ipn.mx.shared.HibernateUtil;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CategoriaController catController = new CategoriaController();
        ProductoController prodController = new ProductoController();

        try {
            Categoria catFisica = Categoria.builder()
                    .nombreCategoria("Electrónica")
                    .descripcionCategoria("Dispositivos y gadgets")
                    .create_at(Date.valueOf(LocalDate.now()))
                    .build();

            CategoriaDTO catDTO = new CategoriaDTO(catFisica);
            catController.registrarCategoria(catDTO);
            System.out.println("-> Categoría 'Electrónica' registrada.");

            Producto prodFisico = Producto.builder()
                    .nombreProducto("Laptop Gamer")
                    .descripcionProducto("Intel i9, 32GB RAM")
                    .precioProducto(new BigDecimal("25500.50"))
                    .existencia(10)
                    .create_at(Date.valueOf(LocalDate.now()))
                    .categoria(catFisica)
                    .build();

            ProductoDTO prodDTO = new ProductoDTO(prodFisico);
            prodController.registrarProducto(prodDTO);
            System.out.println("-> Producto 'Laptop Gamer' registrado exitosamente.");

            System.out.println("\n=== REPORTE DE INVENTARIO ===");
            List<ProductoDTO> listaProductos = prodController.obtenerTodos();

            for (ProductoDTO p : listaProductos) {
                Producto ent = p.getEntidad();
                System.out.printf("ID: %d | Producto: %-15s | Precio: $%8.2f | Categoría: %-12s%n",
                        ent.getIdProducto(),
                        ent.getNombreProducto(),
                        ent.getPrecioProducto(),
                        ent.getCategoria().getNombreCategoria());
            }

        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}