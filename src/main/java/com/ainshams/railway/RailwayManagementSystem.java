package com.ainshams.railway;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class RailwayManagementSystem {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("RailwayPU");
            em = emf.createEntityManager();

            System.out.println("JPA / Hibernate connected to railway_db successfully!");
        } catch (Exception ex) {
            System.err.println("Failed to initialize JPA/Hibernate:");
            ex.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}