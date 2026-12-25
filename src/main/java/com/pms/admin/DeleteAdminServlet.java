package com.pms.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteAdminServlet extends AdminPageServlet {
	private static final long serialVersionUID = 1L;

	public DeleteAdminServlet() {
		super("AdminDelete.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			admins.delete(AuthFilter.adminId(request));
		} catch (SQLException e) {
			throw new ServletException(e);
		}
		request.getSession().invalidate();
		response.sendRedirect("register");
	}
}
