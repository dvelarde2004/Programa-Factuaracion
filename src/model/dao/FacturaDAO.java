package model.dao;

import model.entity.Factura;
import org.hibernate.Session;
import org.hibernate.Transaction;
import model.hibernate.HibernateUtil;

import java.util.List;

public class FacturaDAO {

    // ============================
    // GUARDAR O ACTUALIZAR
    // ============================
    public void saveOrUpdate(Factura factura) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.saveOrUpdate(factura);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ============================
    // BUSCAR POR ID (CON JOIN FETCH)
    // ============================
    public Factura findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT f FROM Factura f " +
                                    "LEFT JOIN FETCH f.lineas " +
                                    "LEFT JOIN FETCH f.cliente " +
                                    "WHERE f.id = :id", Factura.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    // ============================
    // LISTAR TODAS (CON JOIN FETCH)
    // ============================
    public List<Factura> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT DISTINCT f FROM Factura f " +
                                    "LEFT JOIN FETCH f.cliente " +
                                    "ORDER BY f.fecha DESC", Factura.class)
                    .list();
        }
    }

    // ============================
    // BUSCAR POR CLIENTE O Nº FACTURA
    // ============================
    public List<Factura> buscarPorClienteONumero(String texto) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT DISTINCT f FROM Factura f " +
                                    "LEFT JOIN FETCH f.cliente " +
                                    "WHERE LOWER(f.cliente.nom) LIKE LOWER(:txt) " +
                                    "OR LOWER(f.numeroFactura) LIKE LOWER(:txt) " +
                                    "ORDER BY f.fecha DESC", Factura.class)
                    .setParameter("txt", "%" + texto + "%")
                    .list();
        }
    }

    // ============================
    // GENERAR NUEVO Nº FACTURA (CORREGIDO)
    // ============================
    public String generarNuevoNumeroFactura() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String ultimo = session.createQuery(
                            "SELECT f.numeroFactura FROM Factura f ORDER BY f.id DESC",
                            String.class)
                    .setMaxResults(1)
                    .uniqueResult();

            if (ultimo == null || ultimo.isEmpty()) {
                return "F-0001";
            }

            // Aceptar ambos formatos: F-0001 o FAC-0001
            String numeroStr = ultimo
                    .replace("FAC-", "")
                    .replace("F-", "");

            int numero = Integer.parseInt(numeroStr);
            numero++;

            return String.format("F-%04d", numero);
        }
    }

}
