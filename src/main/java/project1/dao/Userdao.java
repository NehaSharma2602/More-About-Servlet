package project1.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import http_session.User;
import project1.entities.UserA;

public class Userdao {
	Connection con;
	PreparedStatement ps;
	
	public Userdao() {
		try {
			Class.forName("org.postgresql.Driver");
			
			System.out.println("Class Loading Done");			
			String url = "jdbc:postgresql://localhost:5432/login";
			String user = "postgres";
			String Password = "root";
			
			con = DriverManager.getConnection(url, user, Password);
			System.out.println("connection done");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	
    public boolean checkUsernameExist(String username) {
        String sql = "SELECT username FROM my_user WHERE username=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
	
	public boolean insert(UserA u) {
		String query = "insert into my_user(name,email,password, phone, username) values(?,?,?,?,?)";
		
		try {
			ps = con.prepareStatement(query);
			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setLong(4, u.getPhone());
			ps.setString(5, u.getUsername());
			
			if(ps.executeUpdate()>0) {
				return true;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
		
	}
	
	public UserA login(String email, String password) {
		UserA u = null;
		try {
			String query = "select * from my_user where email=? and password=? ";
			ps = con.prepareStatement(query); 
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new UserA(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getLong("phone"),
                        rs.getString("username")
                );
            }

		}
		catch (Exception e) {
            e.printStackTrace();
        }
        return u;
	}

}
