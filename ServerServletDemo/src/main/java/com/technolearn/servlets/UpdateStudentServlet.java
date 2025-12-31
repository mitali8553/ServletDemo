package com.technolearn.servlets;

import java.io.IOException;

import com.technolearn.dao.StudentDAO;
import com.technolearn.db.DBConnect;
import com.technolearn.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateStudentServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req , HttpServletResponse resp)
	throws ServletException, IOException{
		int id = Integer.parseInt(req.getParameter("id"));
		String fname = req.getParameter("fname");
		String city = req.getParameter("city");
		
		Student s = new Student(id, fname, city);
		
		StudentDAO dao = new StudentDAO(DBConnect.getConnection());
		boolean update = dao.updateStudent(s);
		
		if(update) {
			resp.sendRedirect("list");
		}else {
			resp.getWriter().println("Update failed");
		}
	}
	
}