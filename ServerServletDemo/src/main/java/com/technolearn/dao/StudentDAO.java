package com.technolearn.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import com.technolearn.model.Student;

public class StudentDAO {

	private Connection conn;

	public StudentDAO(Connection conn) {
		
		this.conn = conn;
	}
	
	
	
	public boolean saveStudent(Student s) {
		boolean f = false;
		try {
			String sql = "INSERT INTO student(fname,city) VALUES(?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, s.getFname());
			ps.setString(2, s.getCity());
			ps.executeUpdate();
			f = true;
		} catch (Exception e) {
			// TODO: handle exception
		   e.printStackTrace();
		}
		return f;
	}
	
	
	public List<Student> getAllStudents(){
		List<Student> list = new ArrayList<Student>();
		try {
			String sql = "SELECT * FROM student";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String fname = rs.getString("fname");
				String city = rs.getString("city");
				
				Student s = new Student(id,fname, city);
				list.add(s);
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return list;
	}
	
	public boolean deleteStudent(int id) {
		boolean f = false;
		try {
			String sql = "DELETE FROM student WHERE id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Student deleted");
			f = true;
		} catch (Exception e) {
			// TODO: handle exception
		   e.printStackTrace();
		}
		
		return f;
	}
	
	public Student getStudentById(int id) {
		Student s = null;
		try {
			String sql = "SELECT * FROM student WHERE id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				s = new Student();
				s.setId(rs.getInt("id"));
				s.setFname(rs.getString("fname"));
				s.setCity(rs.getString("city"));
				
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		 e.printStackTrace();
		}
		
		return s;
	}
	
	public boolean updateStudent(Student s) {
		boolean f = false;
		try {
			String sql = "UPDATE student SET fname=?, city=? where id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, s.getFname());
			ps.setString(2, s.getCity());
			ps.setInt(3, s.getId());
			ps.executeUpdate();
			f = true;
		} catch (Exception e) {
			// TODO: handle exception
		  e.printStackTrace();
		}
		return f;
	}
}
