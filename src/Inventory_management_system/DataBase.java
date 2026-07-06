package Inventory_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataBase {
	Connection con;
	public DataBase() {
		String url = "jdbc:sqlserver://localhost:1433;databaseName=InventoryStore;encrypt=true;trustServerCertificate=true";
		String username = "Humayun";
		String password = "123";
		try {
			this.con = DriverManager.getConnection(url, username, password);
			System.out.println("Database Connected");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void insertData(Product product) {
		try {
			String query = "Insert into Product (id, proName, qty, price,company) values (?, ?, ?, ?, ?)";
			PreparedStatement pstmt = this.con.prepareStatement(query);
			pstmt.setInt(1, product.id);
			pstmt.setString(2, product.proName);
			pstmt.setDouble(3, product.qty);
			pstmt.setInt(4, product.price);
			pstmt.setString(5, product.company);
			pstmt.executeUpdate();
			System.out.println("Data Inserted!!!");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public InventoryList loadData() {
		try {
			InventoryList list = new InventoryList();
			String query = "Select * from Product";
			PreparedStatement pstmt = this.con.prepareStatement(query);
			ResultSet rs =  pstmt.executeQuery();
			while(rs.next()) {
				list.addproduct(rs.getInt("id"), rs.getString("proName"), rs.getDouble("qty"), rs.getInt("price"), rs.getString("company"));
			}
			return list;
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public void deleteData() {
		try {
			String query = "Delete from Product";
			PreparedStatement pstmt = this.con.prepareStatement(query);
			pstmt.executeUpdate();
		}
		catch(SQLException e) {
			
			e.printStackTrace();
		}
	}
}
