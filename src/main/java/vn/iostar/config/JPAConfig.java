package vn.iostar.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceContext;

@PersistenceContext
public class JPAConfig {
	private static final EntityManagerFactory EMF =
		      Persistence.createEntityManagerFactory("dataSource");

		  public static EntityManager getEntityManager() {
		    return EMF.createEntityManager();
		  }
}
