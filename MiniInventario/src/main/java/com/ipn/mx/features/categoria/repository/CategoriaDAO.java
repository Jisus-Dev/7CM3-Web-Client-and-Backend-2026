package com.ipn.mx.features.categoria.repository;

import com.ipn.mx.features.categoria.dto.CategoriaDTO;
import com.ipn.mx.shared.entities.Categoria;
import com.ipn.mx.shared.HibernateUtil;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class CategoriaDAO {

    public void create(CategoriaDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        s.persist(dto.getEntidad());
        t.commit();
    }

    public void update(CategoriaDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        s.merge(dto.getEntidad());
        t.commit();
    }

    public void delete(CategoriaDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        Categoria ent = s.get(Categoria.class, dto.getEntidad().getIdCategoria());
        if (ent != null) {
            s.remove(ent);
        }
        t.commit();
    }

    public CategoriaDTO read(CategoriaDTO dto) {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();
        Categoria ent = s.get(Categoria.class, dto.getEntidad().getIdCategoria());
        t.commit();
        return (ent != null) ? new CategoriaDTO(ent) : null;
    }

    public List<CategoriaDTO> readAll() {
        Session s = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction t = s.getTransaction();
        t.begin();

        Query<Categoria> q = s.createQuery("from Categoria", Categoria.class);
        List<Categoria> entidades = q.getResultList();

        List<CategoriaDTO> resultado = new ArrayList<>();
        for (Categoria c : entidades) {
            resultado.add(new CategoriaDTO(c));
        }

        t.commit();
        return resultado;
    }
}