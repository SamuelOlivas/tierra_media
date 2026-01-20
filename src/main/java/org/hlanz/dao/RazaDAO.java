package org.hlanz.dao;

import org.hlanz.model.Raza;
import org.hlanz.util.HibernateUtil;
import org.hibernate.*;

import java.util.List;

public class RazaDAO {
    // CREATE - Guardar Raza
    public void guardar(Raza raza) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(raza);
            transaction.commit();
            System.out.println("Raza Guardada");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // READ - Leer Raza
    public Raza obtenerPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Raza.class, id);
        }
    }

    // READ - Obtener todas las Razas
    public List<Raza> obtenerTodas() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Raza", Raza.class).list();
        }
    }

    // UPDATE - Actualizar Raza
    public void actualizar(Raza raza) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(raza);
            transaction.commit();
            System.out.println("Raza Actualizada");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // DELETE - Eliminar Raza
    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Raza raza = session.get(Raza.class, id);
            session.delete(raza);
            transaction.commit();
            System.out.println("Raza Eliminada");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // BUSCAR - Buscar Razas por Reino
    public List<Raza> buscarPorReino(String reino) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Raza r WHERE r.reinoOrigen = :reino", Raza.class)
                    .setParameter("reino", reino)
                    .list();
        }
    }

    // OBTENER CON PERSONAJES - Obtener Raza con todos sus personajes
    public Raza obtenerConPersonajes(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Raza r LEFT JOIN FETCH r.personajes WHERE r.id = :id", Raza.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }
}
