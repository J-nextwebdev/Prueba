package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerAdmin {
    private static EntityManager Entity;
    private static final String Unidad = "prueba1POO";

    public static EntityManager getInstance() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(Unidad);
        return  emf.createEntityManager();

    }
}
