package com.pms.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final transient AdminDao admins = new AdminDao();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/AdminRegistration.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		AdminForm form = new AdminForm(request);
		String error = form.validate(true);
		if (error == null) {
			try {
				admins.insert(form);
				response.sendRedirect("login?registered=1");
				return;
			} catch (SQLIntegrityConstraintViolationException e) {
				error = "That user name is already taken.";
			} catch (SQLException e) {
				throw new ServletException(e);
			}
		}
		request.setAttribute("error", error);
		doGet(request, response);
	}
}
