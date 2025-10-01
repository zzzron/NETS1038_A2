package com.rv.a2.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.rv.a2.dao.SignupDao;
import com.rv.a2.model.SignupUser;

/**
 * Servlet implementation class RegistrationServlet
 */
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	private SignupDao signupDao;
	
	public void init() {
		signupDao = new SignupDao();
	}
	
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int userId = Integer.parseInt(request.getParameter("userId"));
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String country = request.getParameter("country");
		int zip = Integer.parseInt(request.getParameter("zip"));
		String email = request.getParameter("email");
		String sex = request.getParameter("sex");
		String[] arrLanguages = request.getParameterValues("language");
		String about = request.getParameter("about");
		
		String languages = "";
		for (int i=0; i<arrLanguages.length; i++) {
			if (i != 0) {
				languages += ", ";
			}
			languages += arrLanguages[i];
		}
		
//		Object[] info = {userId, password, name, address, country, zip, email, sex, languages, about};
		
		SignupUser su = new SignupUser(userId, password, name, address, country, zip, email, sex, languages, about);
		
		

		try {
			signupDao.signupUser(su);
//			for (var item : info) {
//				System.out.println(item);
//			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("RegistrationForm.jsp");
	}

}
