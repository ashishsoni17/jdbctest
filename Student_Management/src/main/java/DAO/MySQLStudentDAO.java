package DAO;

import java.sql.*;

import com.DBConnection;

import exeception.InvalidStudentDataException;
import model.Student;

public class MySQLStudentDAO implements StudentDAO {
	
	Connection con = null ; 
	
	@Override
	public void addStudent(Student student) throws InvalidStudentDataException{
		try {
			
			con = DBConnection.getConnection();
			
			String name = student.getName();
			String email = student.getEmail();
			int age = student.getAge();
			String mobile = student.getMobile();
			
			if(!(email.contains("@"))) {
				throw new InvalidStudentDataException("Invalid Email !");
			}
			
			if(name.isEmpty() || name.matches("[0-9]+")) {
				throw new InvalidStudentDataException("Invalid Name !");
			}
			
			if(age < 0) {
				throw new InvalidStudentDataException("Age must be a positive Integer !");
			}
			
			if(mobile.length() != 10) {
				throw new InvalidStudentDataException("Mobile Number must contain 10 digits !");
			}
			
			String query = "Insert into student (name,email,age,mobile) values (? ,?, ?, ?)";
			
			PreparedStatement ps = con.prepareStatement(query);
            
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, mobile);
            ps.executeUpdate();        
            con.close();		
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

	@Override
	public void displayStudents() {
		
		try {
			con = DBConnection.getConnection();
			String query = "Select * from student";
			PreparedStatement ps = con.prepareStatement(query);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println(String.format("Id: %d  Name: %-8s Email: %-8s age : %d mobileNumber : %s", rs.getInt("id"),rs.getString("name"),rs.getString("email"),rs.getInt("age"),rs.getString("mobile")));
			}
			con.close();
		}
		catch(Exception  e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void updateStudentEmail(String email, String mobile) {
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "UPDATE student SET email = ? WHERE number = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, email);
            ps.setString(2, mobile);

            ps.executeUpdate();
            System.out.println("Email Updated Successfully");

            con.close();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void deleteStudentById(int id) {
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "Delete from student WHERE id = ?";
	
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            con.close();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
