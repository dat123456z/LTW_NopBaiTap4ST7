package vn.iostar.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.dao.UserDao;
import vn.iostar.dao.impl.UserDaoImpl;
import vn.iostar.entity.User;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet{
	private final UserDao userDao = new UserDaoImpl();

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
		      throws ServletException, IOException {
		    req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
		  }

	  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	      throws ServletException, IOException {
	    String username = req.getParameter("username");
	    String password = req.getParameter("password");

	    User u = userDao.findByUsername(username); // viết trong UserDaoImpl
	    if (u == null || !u.getPassword().equals(password)) {
	      req.setAttribute("error", "Sai tài khoản hoặc mật khẩu");
	      req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
	      return;
	    }

	    HttpSession s = req.getSession(true);
	    s.setAttribute("authUserId", u.getUserid());
	    s.setAttribute("authRoleId", u.getRoleid());
	    s.setAttribute("authUsername", u.getUsername());

	    switch (u.getRoleid()) {
	      case 1 -> resp.sendRedirect(req.getContextPath()+"/user/home");
	      case 2 -> resp.sendRedirect(req.getContextPath()+"/manager/home");
	      case 3 -> resp.sendRedirect(req.getContextPath()+"/admin/home");
	      default -> resp.sendRedirect(req.getContextPath()+"/login");
	    }
	  }
}
