package com.rv.a2.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.rv.a2.model.SignupUser;

public class SignupDao {

	public int signupUser(SignupUser su) throws ClassNotFoundException {
		
		// create SQL statement
		String INSERT_USERS_SQL = "INSERT INTO users (userid, password, name, address, country, zip, email, sex, languages, about) VALUES (?, ? ,?, ?, ?, ?, ?, ?, ?, ?);";

		int result = 0;
		Class.forName("com.mysql.cj.jdbc.Driver");

		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/assign2", "root", "Mysql8374")) {
			PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL);
			ps.setInt(1, su.getUserId());
			ps.setString(2, su.getPassword());
			ps.setString(3, su.getName());
			ps.setString(4, su.getAddress());
			ps.setString(5, su.getCountry());
			ps.setInt(6, su.getZip());
			ps.setString(7, su.getEmail());
			ps.setString(8, su.getSex());
			ps.setString(9, su.getLanguages());
			ps.setString(10, su.getAbout());
			
			System.out.println(ps);
			result = ps.executeUpdate();
		} 
		catch (SQLException e) {
			printSQLException(e);
		}
		return result;
	}
	
	private void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {

				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();

				}
				
	}
		}
	}
}
