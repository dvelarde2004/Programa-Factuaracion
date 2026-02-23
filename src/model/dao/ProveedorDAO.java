package model.dao;

import model.entity.Proveedor;
import model.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProveedorDAO {

    public void save(Proveedor proveedor) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(proveedor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void update(Proveedor proveedor) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(proveedor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Proveedor proveedor) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(proveedor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Proveedor findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Proveedor.class, id);
        }
    }

    public Proveedor findByCodigoCatalogo(String codigoCatalogo) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Proveedor> query = session.createQuery(
                    "FROM Proveedor p WHERE p.codigoCatalogo = :codigo", Proveedor.class);
            query.setParameter("codigo", codigoCatalogo);
            return query.uniqueResult();
        }
    }

    public List<Proveedor> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Proveedor p ORDER BY p.codigoCatalogo", Proveedor.class).list();
        }
    }

    public List<Proveedor> findByNombreRepresentante(String nombre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Proveedor> query = session.createQuery(
                    "FROM Proveedor p WHERE p.nombreRepresentante LIKE :nombre", Proveedor.class);
            query.setParameter("nombre", "%" + nombre + "%");
            return query.list();
        }
    }

    public List<Proveedor> findByNifEmpresa(String nif) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Proveedor> query = session.createQuery(
                    "FROM Proveedor p WHERE p.nifEmpresa LIKE :nif", Proveedor.class);
            query.setParameter("nif", "%" + nif + "%");
            return query.list();
        }
    }

    public List<Proveedor> findActivos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Proveedor> query = session.createQuery(
                    "FROM Proveedor p WHERE p.activo = true ORDER BY p.codigoCatalogo", Proveedor.class);
            return query.list();
        }
    }

    public String generarNuevoCodigoCatalogo() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<String> query = session.createQuery(
                    "SELECT p.codigoCatalogo FROM Proveedor p ORDER BY p.id DESC", String.class);
            query.setMaxResults(1);
            String ultimoCodigo = query.uniqueResult();

            if (ultimoCodigo == null || ultimoCodigo.isEmpty()) {
                return "PROV-001";
            }

            // Extraer el número y aumentarlo
            String numeroStr = ultimoCodigo.substring(5); // Asume formato "PROV-XXX"
            try {
                int numero = Integer.parseInt(numeroStr);
                numero++;
                return String.format("PROV-%03d", numero);
            } catch (NumberFormatException e) {
                return "PROV-001";
            }
        }
    }

    public List<Proveedor> buscarProveedores(String texto) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Proveedor> query = session.createQuery(
                    "FROM Proveedor p WHERE " +
                            "LOWER(p.codigoCatalogo) LIKE LOWER(:t) OR " +
                            "LOWER(p.nombreRepresentante) LIKE LOWER(:t) OR " +
                            "LOWER(p.nifEmpresa) LIKE LOWER(:t) OR " +
                            "LOWER(p.dniRepresentante) LIKE LOWER(:t)", Proveedor.class);
            query.setParameter("t", "%" + texto + "%");
            return query.list();
        }
    }

    public List<Proveedor> buscarPorNombreOCif(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Proveedor> lista = session.createQuery(
                "from Proveedor p " +
                        "where p.codigoCatalogo like :t " +
                        "or p.nombreRepresentante like :t " +
                        "or p.dniRepresentante like :t " +
                        "or p.nifEmpresa like :t",
                Proveedor.class
        ).setParameter("t", "%" + texto + "%").list();

        session.close();
        return lista;
    }

}