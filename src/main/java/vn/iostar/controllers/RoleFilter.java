package vn.iostar.controllers;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns={"/user/*","/manager/*","/admin/*","/category/*"})
public class RoleFilter implements Filter {
	@Override 
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
		      throws IOException, ServletException {
		    HttpServletRequest req = (HttpServletRequest) request;
		    HttpServletResponse resp = (HttpServletResponse) response;
		    HttpSession s = req.getSession(false);

		    Integer role = (s == null) ? null : (Integer) s.getAttribute("authRoleId");
		    if (role == null) { resp.sendRedirect(req.getContextPath()+"/login"); return; }

		    String path = req.getRequestURI().substring(req.getContextPath().length());
		    if (path.startsWith("/admin/") && role != 3)       { resp.sendError(403); return; }
		    if (path.startsWith("/manager/") && role != 2 && role != 3) { resp.sendError(403); return; }
		    if (path.startsWith("/user/") && role != 1 && role != 3)    { resp.sendError(403); return; }

		    chain.doFilter(request, response);
		  }
}
