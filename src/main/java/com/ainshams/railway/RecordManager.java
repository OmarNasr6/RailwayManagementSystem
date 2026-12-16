package com.ainshams.railway;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Scanner;

/**
 * Bonus Task 2 - update and delete operations using EntityManager.
 *
 * The demo (main) creates a temporary passenger, updates it, then deletes it,
 * pausing after every step so a pgAdmin screenshot can be taken.
 * Existing seeded data is not touched.
 */
public class RecordManager {

    private final EntityManagerFactory emf;

    public RecordManager(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /** Helper used by the demo: inserts a temporary passenger and returns its id. */
    public Integer createTempPassenger() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Passenger p = new Passenger("Temp", "User", "temp.user@example.com", "29901010100099");
            em.persist(p);
            em.getTransaction().commit();
            return p.getPassengerId();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /** UPDATE: changes the email and first name of an existing passenger. */
    public boolean updatePassenger(Integer passengerId, String newFirstName, String newEmail) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Passenger p = em.find(Passenger.class, passengerId);
            if (p == null) {
                em.getTransaction().rollback();
                return false;
            }
            p.setFirstName(newFirstName);
            p.setEmail(newEmail);
            em.getTransaction().commit();   // Hibernate flushes the UPDATE here
            return true;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /** UPDATE: changes the status of an existing ticket. */
    public boolean updateTicketStatus(Integer ticketId, String newStatus) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Ticket t = em.find(Ticket.class, ticketId);
            if (t == null) {
                em.getTransaction().rollback();
                return false;
            }
            t.setStatus(newStatus);
            em.getTransaction().commit();
            return true;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    /** DELETE: removes a passenger (its phones are removed too via cascade). */
    public boolean deletePassenger(Integer passengerId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Passenger p = em.find(Passenger.class, passengerId);
            if (p == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(p);
            em.getTransaction().commit();   // Hibernate flushes the DELETE here
            return true;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    private static void pause(Scanner in, String msg) {
        System.out.println(">>> " + msg + "  (press Enter to continue)");
        in.nextLine();
    }

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("RailwayPU");
        RecordManager manager = new RecordManager(emf);
        Scanner in = new Scanner(System.in);
        try {
            Integer id = manager.createTempPassenger();
            System.out.println("STEP 1: created temporary passenger with id = " + id);
            pause(in, "Run in pgAdmin: SELECT * FROM passenger;  -> take screenshot BEFORE update");

            boolean updated = manager.updatePassenger(id, "Updated", "updated.user@example.com");
            System.out.println("STEP 2: update executed successfully = " + updated);
            pause(in, "Run in pgAdmin: SELECT * FROM passenger;  -> take screenshot AFTER update");

            boolean deleted = manager.deletePassenger(id);
            System.out.println("STEP 3: delete executed successfully = " + deleted);
            pause(in, "Run in pgAdmin: SELECT * FROM passenger;  -> take screenshot AFTER delete");

            System.out.println("Done.");
        } finally {
            emf.close();
        }
    }
}
