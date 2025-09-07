package vn.iostar.dao;

import java.util.List;

import vn.iostar.entity.Category;


public interface CategoryDao {
	List<Category> findAll();
	void create(Category category);
	void update(Category category);
	void delete(int id);
	List<Category> findById(int id);
	List<Category> findByUserId(int userId);

}
