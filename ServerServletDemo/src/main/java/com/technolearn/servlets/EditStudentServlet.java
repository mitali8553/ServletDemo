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

@WebServlet("/edit")
public class EditStudentServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req , HttpServletResponse resp)
	throws ServletException, IOException{
		String ids = req.getParameter("id");
		
		if(ids == null & ids.trim().equals("")) {
			resp.getWriter().println("Id is Missing");
			return;
		}
		
		int id  = Integer.parseInt(ids);
		StudentDAO dao = new StudentDAO(DBConnect.getConnection());
		Student s = dao.getStudentById(id);
		req.setAttribute("student", s);
		req.getRequestDispatcher("edit_student.jsp").forward(req, resp);
		
	}
	
}