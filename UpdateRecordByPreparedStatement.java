package com.codegnan.jdbcexamples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateRecordByPreparedStatement {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";

	public static void main(String[] args) {
		String updateQuery = "update employee set ename=?, esal=?, eaddr=? where eno=?";

		try (Scanner scanner = new Scanner(System.in);
				Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				PreparedStatement pst = connection.prepareStatement(updateQuery)) {
			pst.setString(1, "nargis");
			pst.setDouble(2, 20000);
			pst.setString(3, "vizag");
			pst.setInt(4, 111);
			int rowsAffected = pst.executeUpdate();
			if (rowsAffected == 1) {
				System.out.println(rowsAffected + " row(s) updated successfully!");
			} else {
				System.out.println("Updation failure.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
