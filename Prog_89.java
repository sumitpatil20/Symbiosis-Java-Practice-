// Prog 66: How to execute Procedure in JDBC in java Program
package com.app;


		import java.sql.*;

		public class Prog_66 {
		    public static void main(String[] args) {
		        try {
		            // Load Driver
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/scdl", "root", "Patil@123");
		            System.out.println("Connected...");

		            // Call procedure
		            CallableStatement cstmt = con.prepareCall("{CALL getEmployees()}");

		            // Execute
		            ResultSet rs = cstmt.executeQuery();

		            // Print results
		            while (rs.next()) {
		                System.out.println(rs.getInt("emp_id") + " " + rs.getString("emp_name")+" "+rs.getFloat("emp_sal"));
		            }

		            // Close resources
		            rs.close();
		            cstmt.close();
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		}

