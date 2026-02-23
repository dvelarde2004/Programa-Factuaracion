package model.dao;

import model.entity.Cliente;
import model.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ClienteDAO {

    public void save(Cliente cliente) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void update(Cliente cliente) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Cliente cliente) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Cliente findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Cliente.class, id);
        }
    }

    public Cliente findByDni(String dni) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Cliente> query = session.createQuery(
                    "FROM Cliente c WHERE c.dni = :dni", Cliente.class);
            query.setParameter("dni", dni);
            return query.uniqueResult();
        }
    }

    public List<Cliente> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Cliente", Cliente.class).list();
        }
    }

    public List<Cliente> findByNombre(String nombre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Cliente> query = session.createQuery(
                    "FROM Cliente c WHERE c.nom LIKE :nom", Cliente.class);
            query.setParameter("nom", "%" + nombre + "%");
            return query.list();
        }
    }

    public List<Cliente> findByTelefono(String telefono) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Cliente> query = session.createQuery(
                    "FROM Cliente c WHERE c.telefonoFijo = :tel OR c.telefonoMovil = :tel",
                    Cliente.class
            );
            query.setParameter("tel", telefono);
            return query.list();
        }
    }

    public List<Cliente> findByWeb(String web) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Cliente> query = session.createQuery(
                    "FROM Cliente c WHERE c.web LIKE :web", Cliente.class);
            query.setParameter("web", "%" + web + "%");
            return query.list();
        }
    }

    public List<Cliente> findAllOrderByNumero() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Cliente c ORDER BY c.id", Cliente.class).list();
        }
    }

    public List<Cliente> findAllOrderByDni() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Cliente c ORDER BY c.dni", Cliente.class).list();
        }
    }

    public List<Cliente> findAllOrderByNombre() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Cliente c ORDER BY c.nom", Cliente.class).list();
        }
    }

    public List<Cliente> buscarClientes(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Cliente> lista = session.createQuery(
                        "FROM Cliente c WHERE " +
                                "LOWER(c.nom) LIKE LOWER(:t) OR " +
                                "LOWER(c.dni) LIKE LOWER(:t) OR " +
                                "LOWER(c.telefonoMovil) LIKE LOWER(:t) OR " +
                                "LOWER(c.telefonoFijo) LIKE LOWER(:t)", Cliente.class)
                .setParameter("t", "%" + texto + "%")
                .list();

        session.close();
        return lista;
    }

    public List<Cliente> buscarPorNombreODni(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Cliente> lista = session.createQuery(
                "from Cliente c where c.nom like :t or c.dni like :t",
                Cliente.class
        ).setParameter("t", "%" + texto + "%").list();
        session.close();
        return lista;
    }




}
