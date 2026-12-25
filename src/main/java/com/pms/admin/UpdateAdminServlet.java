package com.pms.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateAdminServlet extends AdminPageServlet {
	private static final long serialVersionUID = 1L;

	public UpdateAdminServlet() {
		super("AdminUpdate.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		AdminForm form = new AdminForm(request);
		String error = form.validate(false);
		if (error == null) {
			try {
				admins.update(AuthFilter.adminId(request), form);
				response.sendRedirect("profile");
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
