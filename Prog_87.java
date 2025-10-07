// Prog 63 : How to connect Database using java Program
package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Prog_63 {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		 Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306","root","Patil@123");
		   System.out.println("Connection created successfully....");
	}

}
