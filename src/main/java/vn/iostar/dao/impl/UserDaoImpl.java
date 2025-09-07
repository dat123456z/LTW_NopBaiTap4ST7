package vn.iostar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import vn.iostar.config.JPAConfig;
import vn.iostar.dao.UserDao;
import vn.iostar.entity.User;

public class UserDaoImpl implements UserDao{

	@Override
	public List<User> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u ORDER BY u.userid", User.class)
                     .getResultList();
        } finally { em.close(); }

	}

	@Override
	public User findById(Integer id) {
		 EntityManager em = JPAConfig.getEntityManager();
	        try { return em.find(User.class, id); }
	        finally { em.close(); }
	}

	@Override
	public User findByUsername(String username) {
		 EntityManager em = JPAConfig.getEntityManager();
	        try {
	            return em.createQuery(
	                    "SELECT u FROM User u WHERE u.username = :un", User.class)
	                     .setParameter("un", username)
	                     .getSingleResult();
	        } catch (NoResultException e) {
	            return null;
	        } finally { em.close(); }
	}

	@Override
	public void create(User u) {
		 EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try { tx.begin(); em.persist(u); tx.commit(); }
	        catch (Exception e) { if (tx.isActive()) tx.rollback(); throw e; }
	        finally { em.close(); }
		
	}

	@Override
	public void update(User u) {
		 EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try { tx.begin(); em.merge(u); tx.commit(); }
	        catch (Exception e) { if (tx.isActive()) tx.rollback(); throw e; }
	        finally { em.close(); }
		
	}

	@Override
	public void delete(Integer id) {
		  EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try {
	            tx.begin();
	            User ref = em.find(User.class, id);
	            if (ref != null) em.remove(ref);
	            tx.commit();
	        } catch (Exception e) {
	            if (tx.isActive()) tx.rollback();
	            throw e;
	        } finally { em.close(); }
	}
	
}
