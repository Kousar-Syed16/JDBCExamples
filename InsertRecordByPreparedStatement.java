package com.codegnan.jdbcexamples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecordByPreparedStatement {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";
	public static void main(String[] args) {
		String sqlQuery = "insert into employee(eno, ename, esal, eaddr) values(?,?,?,?)";
		try(Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				PreparedStatement pst = connection.prepareStatement(sqlQuery)){
					pst.setInt(1, 333);
					pst.setString(2, "sakina");
					pst.setDouble(3, 25000.00);
					pst.setString(4, "banglore");
					
					int rowsAffected = pst.executeUpdate();
					if(rowsAffected == 1) {
						System.out.println(rowsAffected+" row(s) inserted successfully!");
					}else {
						System.out.println("Insertion failure.");
					}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
