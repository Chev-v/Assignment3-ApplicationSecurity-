package com.xd.week3.ServletSessions;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			response.setContentType("text/html");
			PrintWriter out = response.getWriter();

			HttpSession session = request.getSession(true); // It looks for a session thats alr been created and if there isnt one creates it.
			
			//get the string values using our getattribute function from the data we saved earlier
			String n = (String) session.getAttribute("UserName");
			String n1 = (String) session.getAttribute("Password");
			String n2 = (String) session.getAttribute("PhoneNumber");
			String n3 = (String) session.getAttribute("Email");
			
			session.setMaxInactiveInterval(50);// After 50 seconds of inactivity we will see a disconnection from the user 
			
			out.close();

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response); //ensures data is handled by doget logic so that data stays secure
	}

}
