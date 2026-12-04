package pe.edu.continental.vetcita.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import pe.edu.continental.vetcita.dominio.Cita;
import pe.edu.continental.vetcita.dominio.Mascota;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class CitaRepositorio {

    private final EntityManagerFactory emf;

    public CitaRepositorio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void guardarMascota(Mascota mascota) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(mascota);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void guardar(Cita cita) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(cita);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Cita> citasDelDia(LocalDate fecha) {
        LocalDateTime inicio = fecha.atStartOfDay();
        LocalDateTime fin = fecha.atTime(LocalTime.MAX);

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT c FROM Cita c JOIN FETCH c.mascota " +
                                    "WHERE c.fechaHora BETWEEN :inicio AND :fin " +
                                    "ORDER BY c.fechaHora ASC", Cita.class)
                    .setParameter("inicio", inicio)
                    .setParameter("fin", fin)
                    .getResultList();
        }
    }
}