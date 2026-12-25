package com.pms.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Shows a page about the logged-in admin; shared by profile, update and delete. */
abstract class AdminPageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected final transient AdminDao admins = new AdminDao();
	private final String view;

	AdminPageServlet(String view) {
		this.view = "/WEB-INF/views/" + view;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			Admin admin = admins.findById(AuthFilter.adminId(request));
			if (admin == null) {
				request.getSession().invalidate();
				response.sendRedirect("login");
				return;
			}
			request.setAttribute("admin", admin);
			request.getRequestDispatcher(view).forward(request, response);
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
