package com.pms.property;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/properties")
public class PropertySearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final transient PropertyDao properties = new PropertyDao();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String type = request.getParameter("type");
		if (type != null && !type.trim().isEmpty()) {
			try {
				request.setAttribute("properties", properties.findByType(type.trim()));
			} catch (SQLException e) {
				throw new ServletException(e);
			}
		}
		request.getRequestDispatcher("/WEB-INF/views/SearchProperties.jsp").forward(request, response);
	}
}
