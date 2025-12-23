package dao;

import java.sql.*;
import model.User;

public class UserDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/userdb?useSSL=false&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASS = "root";

	// ---------------- DB CONNECTION ----------------
	public static Connection getConnection() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL, USER, PASS);
	}

	// ---------------- REGISTER USER ----------------
	public boolean registerUser(User user) {
	    boolean status = false;

	    try {
	        Connection con = getConnection();

	        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, user.getName().trim());
	        ps.setString(2, user.getEmail().trim());
	        ps.setString(3, user.getPassword().trim());

	        int rows = ps.executeUpdate();
	        status = rows > 0;

	        con.close();

	    } catch (SQLIntegrityConstraintViolationException e) {
	        System.out.println("❌ Email already exists");
	        e.printStackTrace();
	    } catch (Exception e) {
	        System.out.println("❌ Registration error");
	        e.printStackTrace();
	    }

	    return status;
	}


	// ---------------- LOGIN VALIDATION ----------------
	public boolean validateUser(String email, String password) {
		boolean status = false;

		try {
			Connection con = getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM users WHERE email=? AND password=?");

			ps.setString(1, email.trim());
			ps.setString(2, password.trim());

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				status = rs.getInt(1) > 0;
			}

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

}
