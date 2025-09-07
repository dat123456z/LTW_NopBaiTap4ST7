package vn.iostar.dao;

import java.util.List;

import vn.iostar.entity.User;


public interface UserDao {
	List<User> findAll();
    User findById(Integer id);
    User findByUsername(String username);
    void create(User u);
    void update(User u);
    void delete(Integer id);
}
