package vn.iostar.services.impl;

import java.util.List;

import vn.iostar.dao.UserDao;
import vn.iostar.dao.impl.UserDaoImpl;
import vn.iostar.entity.User;
import vn.iostar.services.UserService;

public class UserServiceImpl implements UserService{
	private final UserDao userDao = new UserDaoImpl();
	@Override public List<User> findAll() { return userDao.findAll(); }
    @Override public User findById(Integer id) { return userDao.findById(id); }
    @Override public User findByUsername(String username) { return userDao.findByUsername(username); }
    @Override public void create(User u) { userDao.create(u); }
    @Override public void update(User u) { userDao.update(u); }
    @Override public void delete(Integer id) { userDao.delete(id); }

    @Override
    public User authenticate(String username, String rawPassword) {
        User u = userDao.findByUsername(username);
        if (u == null) return null;

        return u.getPassword().equals(rawPassword) ? u : null;
    }
}
