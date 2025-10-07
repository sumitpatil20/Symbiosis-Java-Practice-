//Prog 65 How to insert image using JDBC in java Program
package com.app;

		import java.sql.*;
		import java.io.*;

		public class Prog_65 {
		    public static void main(String[] args) {
		        Connection con = null;
		        PreparedStatement pstmt = null;
		        FileInputStream fis = null;

		        try {
		            // Load Driver
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            System.out.println("Driver Loaded...");

		            // Connect to DB
		            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/scdl", "root", "Patil@123");
		            System.out.println("Connection Established...");

		            // SQL Insert Query
		            String sql = "INSERT INTO images(name, photo) VALUES (?, ?)";
		            pstmt = con.prepareStatement(sql);

		            // Set parameters
		            pstmt.setString(1, "Sample Image");

		            // Load image file
		            File file = new File("D:\\Capge3.jpg"); // change path to your image
		            fis = new FileInputStream(file);
		            pstmt.setBinaryStream(2, fis, (int) file.length());

		            // Execute
		            int rows = pstmt.executeUpdate();
		            if (rows > 0) {
		                System.out.println("Image inserted successfully!");
		            }
		        } 
		        catch (Exception e) {
		            e.printStackTrace();
		        } 
		        finally {
		            try {
		                if (fis != null) 
		                	fis.close();
		                if (pstmt != null) 
		                	pstmt.close();
		                if (con != null) 
		                	con.close();
		            } 
		            catch (Exception ex) {
		                ex.printStackTrace();
		            }
		        }
		    }
		}

