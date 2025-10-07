// Prog 64 How to insert data in table using JDBC in java Program
package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Prog_64 {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		//load or register a driver
		Class.forName("com.mysql.cj.jdbc.Driver");
	    System.out.println("Driver load successfully...!");
	    //establish a connection
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/scdl","root","Patil@123");
		System.out.println("Connection created successfully....");
		//create traveler (Statement object)
		Statement stmt = con.createStatement();
		System.out.println("Statement object created");
		//write sql query
		String sql = "insert into employee values(123,'Rahul',50000)";
		// execute query
		int row = stmt.executeUpdate(sql);
		System.out.println("database created successfully...."+row);
		// release resources 
		stmt.close();
	    con.close();
        System.out.println("resource is release successfully");
	}

}
