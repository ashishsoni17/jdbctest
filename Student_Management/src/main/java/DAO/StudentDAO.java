package DAO;

import exeception.InvalidStudentDataException;
import model.Student;

public interface StudentDAO {
	
//	1. Add new Student
	public void addStudent(Student student) throws InvalidStudentDataException ;
	
//	2. View All Students
	public void displayStudents();
	
//	3. Update Student email by using mobile number 
	public void updateStudentEmail(String email, String mobile);
	
//	4. Delete a Student details by using id;
	public void deleteStudentById(int id);
	
}
