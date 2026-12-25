package com.pms.admin;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/** Sends visitors who are not logged in to the login page. */
@WebFilter({ "/profile", "/update", "/delete" })
public class AuthFilter extends HttpFilter {
	private static final long serialVersionUID = 1L;

	static final String ADMIN_ID = "adminId";

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute(ADMIN_ID) == null) {
			response.sendRedirect("login");
			return;
		}
		response.setHeader("Cache-Control", "no-store");
		chain.doFilter(request, response);
	}

	static int adminId(HttpServletRequest request) {
		return (Integer) request.getSession().getAttribute(ADMIN_ID);
	}
}
