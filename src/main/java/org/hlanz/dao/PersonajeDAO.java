package org.hlanz.dao;

import org.hlanz.model.Personaje;
import org.hlanz.util.HibernateUtil;
import org.hibernate.*;

import java.util.List;

public class PersonajeDAO {

    // CREATE - Guardar Personaje
    public void guardar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(personaje);
            transaction.commit();
            System.out.println("Personaje Guardado");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // READ - Obtener Personaje por ID
    public Personaje obtenerPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Personaje.class, id);
        }
    }

    // READ - Obtener todos los Personajes
    public List<Personaje> obtenerTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Personaje", Personaje.class).list();
        }
    }

    // UPDATE - Actualizar Personaje
    public void actualizar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(personaje);
            transaction.commit();
            System.out.println("Personaje Actualizado");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // DELETE - Eliminar Personaje
    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Personaje personaje = session.get(Personaje.class, id);
            if (personaje != null) {
                session.delete(personaje);
                transaction.commit();
                System.out.println("Personaje Eliminado");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // BUSCAR - Buscar Personajes por Raza
    public List<Personaje> buscarPorRaza(Long razaId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Personaje p WHERE p.raza.id = :razaId", Personaje.class)
                    .setParameter("razaId", razaId)
                    .list();
        }
    }

    // BUSCAR - Buscar Personajes por Rango de Nivel de Poder
    public List<Personaje> buscarPorRangoNivelPoder(Double min, Double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Personaje p WHERE p.nivelPoder BETWEEN :min AND :max", Personaje.class)
                    .setParameter("min", min)
                    .setParameter("max", max)
                    .list();
        }
    }

    // BUSCAR - Buscar Personajes por Arma
    public List<Personaje> buscarPorArma(String arma) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Personaje p WHERE p.armaPrincipal = :arma", Personaje.class)
                    .setParameter("arma", arma)
                    .list();
        }
    }

    // OBTENER - Obtener los N Personajes más poderosos
    public List<Personaje> obtenerMasPoderosos(int limite) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Personaje p ORDER BY p.nivelPoder DESC", Personaje.class)
                    .setMaxResults(limite)
                    .list();
        }
    }

    // ESTADÍSTICAS - Obtener estadísticas de personajes por raza
    public List<Object[]> obtenerEstadisticasPorRaza() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT p.raza.nombre, COUNT(p) FROM Personaje p GROUP BY p.raza.nombre", Object[].class)
                    .list();
        }
    }

    // ESTADÍSTICAS - Obtener la raza con más personajes
    public String obtenerRazaMasNumerosa() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Object[] resultado = session.createQuery(
                    "SELECT p.raza.nombre, COUNT(p) as total FROM Personaje p GROUP BY p.raza.nombre ORDER BY total DESC",
                    Object[].class)
                    .setMaxResults(1)
                    .uniqueResult();
            return resultado != null ? (String) resultado[0] : null;
        }
    }

    // BUSCAR - Buscar personajes antiguos (con más de X años de edad)
    public List<Personaje> buscarPersonajesAntiguos(int años) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Personaje p WHERE p.edad > :años ORDER BY p.edad DESC", Personaje.class)
                    .setParameter("años", años)
                    .list();
        }
    }
}
