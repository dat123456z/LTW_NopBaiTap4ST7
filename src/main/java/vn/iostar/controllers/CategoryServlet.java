package vn.iostar.controllers;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.dao.UserDao;
import vn.iostar.dao.impl.UserDaoImpl;
import vn.iostar.entity.Category;
import vn.iostar.entity.User;
import vn.iostar.services.CategoryService;
import vn.iostar.services.impl.CategoryServiceImpl;

@WebServlet(urlPatterns={
		  "/category/list","/category/create","/category/store",
		  "/category/edit","/category/update","/category/delete"})
public class CategoryServlet extends HttpServlet{
	private final CategoryService categoryService = new CategoryServiceImpl();
	  private final UserDao userDao = new UserDaoImpl();

	  private int currentUserId(HttpSession s) {
	    Object uidObj = s.getAttribute("authUserId");
	    return (uidObj instanceof Long) ? ((Long) uidObj).intValue() : (Integer) uidObj;
	  }

	  private Category findOneVisible(Integer role, int uid, int catId) {
	    List<Category> scope = (role != null && role == 3)
	        ? categoryService.findAll()
	        : categoryService.findByUserId(uid);
	    return scope.stream().filter(c -> c.getId() == catId).findFirst().orElse(null);
	  }

	  @Override
	  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	      throws ServletException, IOException {

	    HttpSession s = req.getSession(false);
	    Integer role = (Integer) s.getAttribute("authRoleId");
	    int uid = currentUserId(s);
	    String path = req.getServletPath();

	    switch (path) {
	      case "/category/list" -> {
	        if (role != null && role == 3) {
	          // Admin không dùng list.jsp → quay về dashboard admin
	          resp.sendRedirect(req.getContextPath() + "/admin/home");
	          return;
	        }
	        List<Category> list = categoryService.findByUserId(uid);
	        req.setAttribute("list", list);
	        req.getRequestDispatcher("/WEB-INF/views/category/list.jsp").forward(req, resp);
	      }

	      case "/category/create" -> {
	        req.getRequestDispatcher("/WEB-INF/views/category/form.jsp").forward(req, resp);
	      }

	      case "/category/edit" -> {
	        int id = Integer.parseInt(req.getParameter("id"));
	        Category c = findOneVisible(role, uid, id);
	        if (c == null) { resp.sendError(404); return; }
	        if (role != null && role != 3 && !Objects.equals(c.getUser().getUserid(), uid)) {
	          resp.sendError(403); return;
	        }
	        req.setAttribute("c", c);
	        req.getRequestDispatcher("/WEB-INF/views/category/form.jsp").forward(req, resp);
	      }

	      case "/category/delete" -> {
	        int id = Integer.parseInt(req.getParameter("id"));
	        Category c = findOneVisible(role, uid, id);
	        if (c == null) { resp.sendError(404); return; }
	        if (role != null && role != 3 && !Objects.equals(c.getUser().getUserid(), uid)) {
	          resp.sendError(403); return;
	        }
	        categoryService.delete(id);
	        String back = (role != null && role == 3) ? "/admin/home" : "/category/list";
	        resp.sendRedirect(req.getContextPath() + back);          // ✅ admin quay về dashboard
	      }

	      default -> resp.sendError(404);
	    }
	  }

	  @Override
	  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	      throws ServletException, IOException {

	    HttpSession s = req.getSession(false);
	    Integer role = (Integer) s.getAttribute("authRoleId");
	    int uid = currentUserId(s);
	    String path = req.getServletPath();

	    switch (path) {
	      case "/category/store" -> {
	        String name = req.getParameter("categoryname");
	        User owner = userDao.findById(uid);

	        Category c = new Category();
	        c.setCategoryname(name);
	        c.setUser(owner);

	        categoryService.create(c);
	        String back = (role != null && role == 3) ? "/admin/home" : "/category/list";
	        resp.sendRedirect(req.getContextPath() + back);          // ✅
	      }

	      case "/category/update" -> {
	        int id = Integer.parseInt(req.getParameter("id"));
	        String name = req.getParameter("categoryname");

	        Category c = findOneVisible(role, uid, id);
	        if (c == null) { resp.sendError(404); return; }
	        if (role != null && role != 3 && !Objects.equals(c.getUser().getUserid(), uid)) {
	          resp.sendError(403); return;
	        }

	        c.setCategoryname(name);
	        categoryService.update(c);
	        String back = (role != null && role == 3) ? "/admin/home" : "/category/list";
	        resp.sendRedirect(req.getContextPath() + back);          // ✅
	      }

	      default -> resp.sendError(404);
	    }
	  }
}
