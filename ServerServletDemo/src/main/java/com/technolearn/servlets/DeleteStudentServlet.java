package com.technolearn.servlets;

import java.io.IOException;

import com.technolearn.dao.StudentDAO;
import com.technolearn.db.DBConnect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteStudentServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req , HttpServletResponse resp)
	throws ServletException , IOException {
		System.out.println("Delete Servlet" );
		int id = Integer.parseInt(req.getParameter("id"));
		System.out.println("Got Id" + id);
		StudentDAO dao = new StudentDAO(DBConnect.getConnection());
		System.out.println("Database Connected");
		dao.deleteStudent(id);
		System.out.println("Redirect to List");
		resp.sendRedirect("list");
	}
	
}