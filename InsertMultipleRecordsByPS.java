package com.codegnan.jdbcexamples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertMultipleRecordsByPS {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";

	public static void main(String[] args) {
		String sqlQuery = "insert into employee(eno, ename, esal, eaddr) values(?,?,?,?)";
		try (Scanner scanner = new Scanner(System.in);
				Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				PreparedStatement pst = connection.prepareStatement(sqlQuery)) {
			System.out.println("Enter number of records to insert: ");
			int numberOfRecords = scanner.nextInt();
			for (int i = 0; i < numberOfRecords; i++) {
				System.out.println("Enter Employee Number:");
				int eno = scanner.nextInt();
				System.out.println("Enter Employee Name:");
				String ename = scanner.next();
				System.out.println("Enter Employee Salary:");
				double esal = scanner.nextDouble();
				System.out.println("Enter Employee Address:");
				String eaddr = scanner.next();
				pst.setInt(1, eno);
				pst.setString(2, ename);
				pst.setDouble(3, esal);
				pst.setString(4, eaddr);

				int rowsAffected = pst.executeUpdate();
				if (rowsAffected == 1) {
					System.out.println((i + 1) + " row(s) inserted successfully!");
				} else {
					System.out.println("Insertion failure.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
