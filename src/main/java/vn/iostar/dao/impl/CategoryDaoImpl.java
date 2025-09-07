package vn.iostar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import vn.iostar.config.JPAConfig;
import vn.iostar.dao.CategoryDao;
import vn.iostar.entity.Category;

public class CategoryDaoImpl implements CategoryDao{
	 @Override
	    public List<Category> findAll() {
	        EntityManager em = JPAConfig.getEntityManager();
	        try {
	            // Truy vấn trực tiếp, tránh phụ thuộc NamedQuery chưa khai báo
	            TypedQuery<Category> q = em.createQuery(
	                "SELECT c FROM Category c ORDER BY c.id", Category.class);
	            return q.getResultList();
	        } finally {
	            em.close(); // luôn đóng
	        }
	    }

	    @Override
	    public void create(Category category) {
	        EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try {
	            tx.begin();
	            em.persist(category);
	            tx.commit();
	        } catch (Exception e) {
	            if (tx.isActive()) tx.rollback();
	            throw e;
	        } finally {
	            em.close();
	        }
	    }

	    @Override
	    public void update(Category category) {
	        EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try {
	            tx.begin();
	            em.merge(category);
	            tx.commit();
	        } catch (Exception e) {
	            if (tx.isActive()) tx.rollback();
	            throw e;
	        } finally {
	            em.close();
	        }
	    }

	    @Override
	    public void delete(int cateid) {
	        EntityManager em = JPAConfig.getEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try {
	            tx.begin();
	            Category category = em.find(Category.class, cateid);
	            if (category != null) {
	                em.remove(category);
	            } else {
	                // nếu muốn báo lỗi rõ ràng:
	                 throw new IllegalArgumentException("Không tìm thấy Category id=" + cateid);
	            }
	            tx.commit(); // 🔴 BẮT BUỘC: thiếu dòng này sẽ không xóa được
	        } catch (Exception e) {
	            if (tx.isActive()) tx.rollback();
	            throw e;
	        } finally {
	            em.close();
	        }
	    }

	    @Override
	    public List<Category> findById(int userId) {
	        EntityManager em = JPAConfig.getEntityManager();
	        try {
	            return em.createQuery("SELECT c FROM Category c WHERE c.user.userid = :uid", Category.class)
	                     .setParameter("uid", userId)
	                     .getResultList();
	        } finally {
	            em.close();
	        }
	    }
	    
	    @Override
	    public List<Category> findByUserId(int uid) {
	        EntityManager em = JPAConfig.getEntityManager();
	        try {
	            return em.createQuery(
	                "SELECT c FROM Category c WHERE c.user.userid = :uid ORDER BY c.id",
	                Category.class
	            )
	            .setParameter("uid", (long) uid) // vì userid trong User là kiểu long
	            .getResultList();
	        } finally {
	            em.close();
	        }
	    }


}
