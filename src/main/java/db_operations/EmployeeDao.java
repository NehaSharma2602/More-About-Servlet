package db_operations;

import java.sql.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDao {
	Connection con;
	PreparedStatement ps;
	
	public void connect() {
		try {
			Class.forName("org.postgresql.Driver");
			
			String url = "jdbc:postgresql://localhost:5432/m10_servlet";
			String user = "postgres";
			String Password = "root";
			
			con = DriverManager.getConnection(url, user, Password);
			System.out.println("connection done");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public boolean addEmployee(Employee emp) {
		String querry = "insert into employee(name, email, phone, doj,skills,department,gender) values(?,?,?,?,?,?,?)";
		
		try {
			ps = con.prepareStatement(querry);
			
			
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getEmail());
			ps.setLong(3, emp.getPhone());
			ps.setDate(4, emp.getDoj());
			Array skills = con.createArrayOf("varchar", emp.getSkills());
			ps.setArray(5, skills);
			ps.setString(6, emp.getDepartment());
			ps.setString(1, emp.getGender());
			
			if(ps.executeUpdate() >0) {
				 	return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
