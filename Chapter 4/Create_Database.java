//package javaapplication;
import java.sql.*;

public class Create_Database
{
	static final String URL="jdbc:mysql://localhost";
	static final String USER="root";
	static final String PASS="";

	public static void main(String args[])
	{
		try
		{
			Connection conn=DriverManager.getConnection(URL,USER,PASS);
			Statement stmt=conn.createStatement();
			String sql="Create Database Student";
			stmt.executeUpdate(sql);
			System.out.print("Database Created Successfully");
		}
	
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}