package com.codegnan.jdbcexamples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RetrieveSingleRecordByPS {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";
	public static void main(String[] args) {
		String sqlQuery = "select * from employee where eno=?";
		try(Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				PreparedStatement pst = connection.prepareStatement(sqlQuery)){
					pst.setInt(1, 222);
					ResultSet rs = pst.executeQuery();
					System.out.println("ENO\tENAME\tESAL\tEADDR");
					System.out.println("========================================");
					while(rs.next()) {
						int eno = rs.getInt(1);
						String ename = rs.getString(2);
						double esal = rs.getDouble(3);
						String eaddr = rs.getString(4);
						System.out.println(eno+"\t"+ename+"\t"+esal+"\t"+eaddr);
						System.out.println("----------------------------------------");
					}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}


