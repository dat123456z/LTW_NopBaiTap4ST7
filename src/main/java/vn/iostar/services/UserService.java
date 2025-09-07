package vn.iostar.services;

import java.util.List;

import vn.iostar.entity.User;

public interface UserService {
	 List<User> findAll();
	    User findById(Integer id);
	    User findByUsername(String username);
	    void create(User u);
	    void update(User u);
	    void delete(Integer id);

	    // tiện cho đăng nhập (trả null nếu sai)
	    User authenticate(String username, String rawPassword);
}
