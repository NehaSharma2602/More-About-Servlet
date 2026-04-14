package db_operations;

import java.sql.Date;

public class Employee {
	
	private String name;
	
	private String email;
	
	private Long phone;
	
	private Date doj;
	
	private String gender;
	
	private String department;
	
	private String[] skills;
	
	
	
	public Employee(String name, String email, Long phone, Date doj, String gender, String department,
			String[] skills) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.setDoj(doj);
		this.gender = gender;
		this.department = department;
		this.skills = skills;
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

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}
	public String[] getSkills() {
		return skills;
	}

	public void setSkills(String[] skills) {
		this.skills = skills;
	}




	public Date getDoj() {
		return doj;
	}




	public void setDoj(Date doj) {
		this.doj = doj;
	}

	

	

	
	
	
}
