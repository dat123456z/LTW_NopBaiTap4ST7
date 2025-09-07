package vn.iostar.controllers;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.entity.Category;
import vn.iostar.services.CategoryService;
import vn.iostar.services.impl.CategoryServiceImpl;


@WebServlet(urlPatterns={"/user/home","/manager/home","/admin/home"})
public class HomeServlet extends HttpServlet{
	private final CategoryService categoryService = new CategoryServiceImpl();

	  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	      throws ServletException, IOException {
	    HttpSession s = req.getSession(false);
	    Long uidObj = (Long) s.getAttribute("authUserId");
	    int uid = uidObj.intValue();

	    String uri = req.getRequestURI();

	    List<Category> list =
	        uri.endsWith("/manager/home") ? categoryService.findAll()  // ✅ manager thấy tất cả
	                                      : categoryService.findAll(); // admin & user (tuỳ bạn)

	    req.setAttribute("list", list);

	    String view = uri.endsWith("/admin/home")    ? "/WEB-INF/views/admin/home.jsp"
	               : uri.endsWith("/manager/home")   ? "/WEB-INF/views/manager/home.jsp"
	                                                 : "/WEB-INF/views/user/home.jsp";
	    req.getRequestDispatcher(view).forward(req, resp);
	  }
}
