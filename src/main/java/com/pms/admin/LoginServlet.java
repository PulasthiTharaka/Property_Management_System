package com.pms.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final transient AdminDao admins = new AdminDao();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/ALogin.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("uname");
		String password = request.getParameter("password");
		try {
			Admin admin = name == null || password == null ? null
					: admins.authenticate(name.trim(), password);
			if (admin == null) {
				request.setAttribute("error", "Your user name or password is incorrect.");
				doGet(request, response);
				return;
			}
			request.getSession();
			request.changeSessionId();
			request.getSession().setAttribute(AuthFilter.ADMIN_ID, admin.getId());
			response.sendRedirect("profile");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
