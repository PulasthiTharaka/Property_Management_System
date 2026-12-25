package com.pms.admin;

import javax.servlet.annotation.WebServlet;

@WebServlet("/profile")
public class ProfileServlet extends AdminPageServlet {
	private static final long serialVersionUID = 1L;

	public ProfileServlet() {
		super("AdminProfile.jsp");
	}
}
