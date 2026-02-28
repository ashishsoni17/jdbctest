package com;

import java.util.Scanner;

import DAO.MySQLStudentDAO;
import exeception.InvalidStudentDataException;
import model.Student;

public class App {
	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}	

		int op = 0;

		while (op != -1) {
			
			System.out.println("Enter which Operation to perform : ");
			System.out.println("1.  To Add new Student ");
			System.out.println("2.  View all Students");
			System.out.println("3.  Update Student Email by Mobile Number");
			System.out.println("4.  Delete a Student By Id");
			System.out.println("-1. Exit");

			Scanner sc = new Scanner(System.in);
			op = sc.nextInt();
			
			switch (op) {

			case 1: {
				System.out.println("Enter name : ");
				String name = sc.nextLine();
				System.out.println("Enter Email : ");
				String email = sc.next();
				System.out.println("Enter age : ");
				int age = sc.nextInt();
				System.out.println("Enter Mobile : ");
				String mobile = sc.nextLine();

				Student s = new Student(name, email, age, mobile);

				MySQLStudentDAO stud = new MySQLStudentDAO();
				try {
					stud.addStudent(s);
				} catch (InvalidStudentDataException e) {
					e.printStackTrace();
				}
				
				break;
			}
			case 2: {
				MySQLStudentDAO stud = new MySQLStudentDAO();
				stud.displayStudents();
				break;
			}
			case 3: {

				MySQLStudentDAO stud = new MySQLStudentDAO();

				String name = sc.nextLine();
				System.out.println("Enter Email : ");
				String email = sc.next();
				System.out.println("Enter Mobile : ");
				String mobile = sc.nextLine();
				stud.updateStudentEmail(email, mobile);
				break;

			}
			case 4: {
				MySQLStudentDAO stud = new MySQLStudentDAO();
				System.out.println("Enter ID : ");
				int id = sc.nextInt();
				stud.deleteStudentById(id);
				break;
			}
			case -1:{
				System.out.println("EXIT !");
				op = -1;
			}				
			}
		}
	}
}
