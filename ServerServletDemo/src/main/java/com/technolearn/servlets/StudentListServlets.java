package com.technolearn.servlets;

import java.io.IOException;
import java.util.List;

import com.technolearn.dao.StudentDAO;
import com.technolearn.db.DBConnect;
import com.technolearn.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/list")
public class StudentListServlets extends HttpServlet {

	protected void doGet(HttpServletRequest req , HttpServletResponse resp)
	throws ServletException, IOException{
		
		StudentDAO dao = new StudentDAO(DBConnect.getConnection());
		List<Student> student = dao.getAllStudents();
		
		req.setAttribute("student", student);
		req.getRequestDispatcher("student_list.jsp").forward(req, resp);
	}
}
