package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StaticOperations {
	public void SaveEmployee() {
	
	    try {
			Class.forName("com.mysql.cj.jdbc.Driver");// server link
		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcB15","root","root");// connection link
			Statement stmt=con.createStatement(); 
			int insertedRows=stmt.executeUpdate("insert into employee(name,dept,salary,city)values('Adhi','aws',50000,'Bandar')");
			System.out.println("inserted rows"+insertedRows);
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
	public void UpdateEmployee() {    // update data from database.
		
	    try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcB15","root","root");
			Statement stmt=con.createStatement();
			int insertedRows=stmt.executeUpdate("update employee set city='Mumbai'where eid=8");
			System.out.println("inserted rows"+insertedRows);
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
public void DeleteEmployee() {  // delete data from database
		
	    try {
			Class.forName("com.mysql.cj.jdbc.Driver"); // load driver. get classnotfoundexception
		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcB15","root","root");// connection eshtablishment.
			Statement stmt=con.createStatement();
			int insertedRows=stmt.executeUpdate("delete from employee where eid=8");
			System.out.println("inserted rows"+insertedRows);
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

   public void getAllEmps() {   // read the data from database.
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcB15","root","root");
	Statement stmt=con.createStatement();
	ResultSet rs=stmt.executeQuery("select*from employee");
	    while(rs.next()) {
	    	int id=rs.getInt(1);
	    	String name=rs.getString(2);
	    	String dept=rs.getString(3);
	    	long salary=rs.getLong(4);
	    	String city=rs.getString(5);
	    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +dept +"salary:: " +salary +"city:: " +city);
	    }
	    	con.close();
	    	
	    	  
	} catch (ClassNotFoundException |SQLException e) {
		e.printStackTrace();
	}
	
}
	
	
	public static void main(String[] args) {
		StaticOperations sop=new StaticOperations();
		//sop.SaveEmployee();
		//sop.UpdateEmployee();
		//sop.DeleteEmployee();
		sop.getAllEmps();
	}

}
// inser,update,delete operations in data base.
