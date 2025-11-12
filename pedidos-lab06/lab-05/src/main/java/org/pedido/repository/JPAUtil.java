package org.pedido.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class JPAUtil {
    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("UN-PEDIDO");
    public static EntityManager em() {
        return EMF.createEntityManager(); }
}



