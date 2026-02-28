package model;

public class Student {
	
	private int id;
	private String name;
	private String email;
	private int age;
	private String mobile;
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public Student() {
		
	}
	
	public Student(String name,String email,int age,String mobile) {
		this.name = name;
		this.email = email;
		this.age = age;
		this.mobile = mobile;
	}
}
