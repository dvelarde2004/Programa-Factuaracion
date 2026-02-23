package model.dao;

import model.entity.Articulo;
import model.entity.Proveedor;
import model.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ArticuloDAO {

    public void save(Articulo articulo) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(articulo);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void update(Articulo articulo) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(articulo);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Articulo articulo) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(articulo);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Articulo findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Articulo.class, id);
        }
    }

    public Articulo findByCodigo(String codigo) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Articulo> query = session.createQuery(
                    "FROM Articulo a WHERE a.codigoArticulo = :codigo", Articulo.class);
            query.setParameter("codigo", codigo);
            return query.uniqueResult();
        }
    }

    public List<Articulo> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Articulo a ORDER BY a.codigoArticulo", Articulo.class).list();
        }
    }

    public List<Articulo> findByDescripcion(String descripcion) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Articulo> query = session.createQuery(
                    "FROM Articulo a WHERE a.descripcion LIKE :desc", Articulo.class);
            query.setParameter("desc", "%" + descripcion + "%");
            return query.list();
        }
    }

    public List<Articulo> findActivos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Articulo> query = session.createQuery(
                    "FROM Articulo a WHERE a.activo = true ORDER BY a.codigoArticulo", Articulo.class);
            return query.list();
        }
    }

    public List<Articulo> buscarArticulos(String texto) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Articulo> query = session.createQuery(
                    "FROM Articulo a WHERE " +
                            "LOWER(a.codigoArticulo) LIKE LOWER(:t) OR " +
                            "LOWER(a.descripcion) LIKE LOWER(:t) OR " +
                            "LOWER(a.descripcionCorta) LIKE LOWER(:t)", Articulo.class);
            query.setParameter("t", "%" + texto + "%");
            return query.list();
        }
    }

    public String generarNuevoCodigo() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<String> query = session.createQuery(
                    "SELECT a.codigoArticulo FROM Articulo a ORDER BY a.id DESC", String.class);
            query.setMaxResults(1);
            String ultimoCodigo = query.uniqueResult();

            if (ultimoCodigo == null || ultimoCodigo.isEmpty()) {
                return "ART-001";
            }

            // Extraer el número y aumentarlo
            String numeroStr = ultimoCodigo.substring(4); // Asume formato "ART-XXX"
            try {
                int numero = Integer.parseInt(numeroStr);
                numero++;
                return String.format("ART-%03d", numero);
            } catch (NumberFormatException e) {
                return "ART-001";
            }
        }
    }

    public List<Articulo> buscarPorCodigoODescripcion(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Articulo> lista = session.createQuery(
                "from Articulo a where a.codigoArticulo like :t or a.descripcion like :t",
                Articulo.class
        ).setParameter("t", "%" + texto + "%").list();
        session.close();
        return lista;
    }

    public List<Articulo> buscarActivosPorProveedor(Proveedor proveedor) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Articulo> lista = session.createQuery(
                        "from Articulo a " +
                                "where a.activo = true and (" +
                                "a.proveedor = :p or " +
                                "a.codigoCatalogoProveedor = :codigo" +
                                ")",
                        Articulo.class
                )
                .setParameter("p", proveedor)
                .setParameter("codigo", proveedor.getCodigoCatalogo())
                .list();

        session.close();
        return lista;
    }

}