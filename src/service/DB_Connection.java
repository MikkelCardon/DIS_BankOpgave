package service;

import java.sql.*;

public class DB_Connection {
	private static Connection connection;

	public static void establishConnection(){
		try {
			String url = "jdbc:sqlserver://DESKTOP-KQNO6AD\\SQLEXPRESS;databaseName=bankOpgave;user=sa;password=CARDONDB;";
			connection = DriverManager.getConnection(url);

		}
		catch (SQLException e){
			System.out.println(e.getMessage());
			System.out.println(e.getErrorCode());
			if (e.getErrorCode() == 547) System.out.println("FEJL: Klub har foreign key til hold");

		}
		catch (Exception e) {
			System.out.println("fejl:  " + e.getMessage());
		}
	}

	public static Connection getConnection() {
		return connection;
	}
}
