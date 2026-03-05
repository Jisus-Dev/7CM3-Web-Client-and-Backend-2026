package com.ipn.mx.features.productos.repository;

import com.ipn.mx.features.productos.dto.ProductoDTO;
import com.ipn.mx.shared.entities.Producto;
import com.ipn.mx.shared.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void create(ProductoDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        s.persist(dto.getEntidad());
        t.commit();
    }

    public void update(ProductoDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        s.merge(dto.getEntidad());
        t.commit();
    }

    public void delete(ProductoDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        Producto ent = s.get(Producto.class, dto.getEntidad().getIdProducto());
        if (ent != null) {
            s.remove(ent);
        }
        t.commit();
    }

    public ProductoDTO read(ProductoDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        Producto ent = s.get(Producto.class, dto.getEntidad().getIdProducto());
        t.commit();
        return (ent != null) ? new ProductoDTO(ent) : null;
    }

    public List<ProductoDTO> readAll() {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        Query<Producto> q = s.createQuery("from Producto", Producto.class);
        List<Producto> entidades = q.getResultList();

        List<ProductoDTO> resultado = new ArrayList<>();
        for (Producto p : entidades) {
            resultado.add(new ProductoDTO(p));
        }
        t.commit();
        return resultado;
    }
}