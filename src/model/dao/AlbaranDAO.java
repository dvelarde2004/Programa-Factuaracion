package model.dao;

import model.entity.Albaran;
import model.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AlbaranDAO {

    // ---------------------------------------------------------
    // GUARDAR O ACTUALIZAR
    // ---------------------------------------------------------
    public void saveOrUpdate(Albaran albaran) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.saveOrUpdate(albaran);
        tx.commit();
        session.close();
    }

    // ---------------------------------------------------------
    // BUSCAR POR ID (CON JOIN FETCH PARA EVITAR LazyInitializationException)
    // ---------------------------------------------------------
    public Albaran findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Albaran a = session.createQuery(
                        "select distinct alb from Albaran alb " +
                                "left join fetch alb.lineas " +
                                "left join fetch alb.cliente " +
                                "where alb.id = :id",
                        Albaran.class
                )
                .setParameter("id", id)
                .uniqueResult();

        session.close();
        return a;
    }

    // ---------------------------------------------------------
    // BUSCAR TODOS
    // ---------------------------------------------------------
    public List<Albaran> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Albaran> lista = session.createQuery("from Albaran", Albaran.class).list();
        session.close();
        return lista;
    }

    // ---------------------------------------------------------
    // BUSCAR POR CLIENTE O NÚMERO
    // ---------------------------------------------------------
    public List<Albaran> buscarPorClienteONumero(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Albaran> lista = session.createQuery(
                        "from Albaran a " +
                                "where a.numeroAlbaran like :t " +
                                "or a.cliente.nom like :t",
                        Albaran.class
                )
                .setParameter("t", "%" + texto + "%")
                .list();

        session.close();
        return lista;
    }

    // ---------------------------------------------------------
    // BUSCAR POR NÚMERO (CON JOIN FETCH)
    // ---------------------------------------------------------
    public Albaran findByNumero(String numero) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Albaran albaran = session.createQuery(
                        "select distinct alb from Albaran alb " +
                                "left join fetch alb.lineas " +
                                "left join fetch alb.cliente " +
                                "where alb.numeroAlbaran = :num",
                        Albaran.class
                )
                .setParameter("num", numero)
                .uniqueResult();

        session.close();
        return albaran;
    }

    // ---------------------------------------------------------
    // GENERAR NUEVO NÚMERO DE ALBARÁN
    // ---------------------------------------------------------
    public String generarNuevoNumeroAlbaran() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String ultimo = session.createQuery(
                        "select a.numeroAlbaran from Albaran a order by a.id desc",
                        String.class
                )
                .setMaxResults(1)
                .uniqueResult();

        session.close();

        if (ultimo == null) {
            return "ALB-0001";
        }

        try {
            int num = Integer.parseInt(ultimo.replace("ALB-", ""));
            num++;
            return String.format("ALB-%04d", num);
        } catch (Exception e) {
            return "ALB-0001";
        }
    }
}
