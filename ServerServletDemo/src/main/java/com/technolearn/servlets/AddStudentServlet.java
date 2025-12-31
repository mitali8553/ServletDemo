package com.technolearn.servlets;

import java.io.IOException;
import java.net.http.HttpClient;

import com.technolearn.dao.StudentDAO;
import com.technolearn.db.DBConnect;
import com.technolearn.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddStudentServlet extends HttpServlet{

	protected void doPost(HttpServletRequest req , HttpServletResponse resp)
	throws IOException, ServletException {
		resp.getWriter().println("Post Working");
		String fname = req.getParameter("fname");
		String city = req.getParameter("city");
		
		Student s = new Student(fname, city);
		StudentDAO dao = new StudentDAO(DBConnect.getConnection());
		
		if (dao.saveStudent(s)) {
			req.getRequestDispatcher("success.jsp").forward(req, resp);
			
		} else {
             req.getRequestDispatcher("error.jsp").forward(req, resp);
		}
	}
	
}