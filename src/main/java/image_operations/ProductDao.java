package image_operations;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class ProductDao {
	Connection con;
	PreparedStatement ps;
	ResultSet rs;
	
	public ProductDao() {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Class Loading Done");			
			String url = "jdbc:postgresql://localhost:5432/product";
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
	public boolean addProduct(Product prod, InputStream is) {
		
		String query = "insert into products(name,price,rating, image) values(?,?,?,?)";
		
		try {
			ps = con.prepareStatement(query);
			ps.setString(1, prod.getName());
			ps.setDouble(2, prod.getPrice());
			ps.setDouble(3, prod.getRating());
			
			ps.setBinaryStream(4, is);
			
			if(ps.executeUpdate()>0) {
				return true;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	public Product findProductById(int id) {
		String query = "select * from products where id= ?";
		try {
			ps = con.prepareStatement(query);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if(rs.next()) {
				return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getDouble("rating"), rs.getBytes("image"));
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	
	
	
	public static void main(String[] args) {
		ProductDao dao = new ProductDao();
	}
}
