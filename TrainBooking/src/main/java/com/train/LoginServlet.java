package com.train;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();

		String username = req.getParameter("uname");
		String password = req.getParameter("pwd");

		LoginDAO dao = new LoginDAO();
		UserBean ub = dao.checkLogin(username, password);
		if (ub == null) {
			// success
			out.println("<h3>invalid Username or Password</h3>");
			req.getRequestDispatcher("Login.html").include(req, res);

		} else {

			req.getRequestDispatcher("register.html").forward(req, res);

		}
	}

}
