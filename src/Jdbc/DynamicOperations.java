package Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DynamicOperations {
	
	public void SaveEmployee(String name,String dept,long salary,String city) throws SQLException {
		
	 Connection con= JdbcUtil.getConnection();
	 try {
		PreparedStatement ptst= con.prepareStatement("insert into employee(name,dept,salary,city)values(?,?,?,?)");
		                  ptst.setString(1,name);
		                  ptst.setString(2,dept);
		                  ptst.setLong(3,salary);
		                  ptst.setString(4,city);
		                  int insertedRows=ptst.executeUpdate();
		                  System.out.println(insertedRows);
	} catch (SQLException e) {
		e.printStackTrace();
	}finally {
		con.close();
	}
	 
	
	}
//*************************************************************************************************	
	public void UpdateEmployee(String name,String dept) throws SQLException {
		
		 Connection con= JdbcUtil.getConnection();
		 try {
			PreparedStatement ptst= con.prepareStatement("update employee set name=?,dept=? where eid=2");
			                  ptst.setString(1,name);
			                  ptst.setString(2,dept);
			                  
			      
			                  int insertedRows=ptst.executeUpdate();
			                  System.out.println(insertedRows);
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
//********************************************************************************************************	
	public void DeleteEmployee(int eid) throws SQLException {
		 Connection con= JdbcUtil.getConnection();
		 try {
			PreparedStatement ptst= con.prepareStatement("delete from employee where eid=?");
			                  ptst.setInt(1, eid);
			              int insertedRows=ptst.executeUpdate(); // delete data from existing schema --update,delete,add,
			                  System.out.println(insertedRows);
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
//*********************************************************************************************************************	
	public void ReadEmployee(int eid) throws SQLException {
		 Connection con= JdbcUtil.getConnection();
		 try {
			PreparedStatement ptst= con.prepareStatement("select*from employee where eid=?");
			ptst.setInt(1, eid);
			ResultSet rs=ptst.executeQuery();  // get data from exsiting schema 
			
		    while(rs.next()) {
		    	String name=rs.getString(2);
		    	String dept=rs.getString(3);
		    	long salary=rs.getLong(4);
		    	String city=rs.getString(5);
		    	System.out.println("id:: " +eid +"name:: " +name +"dept:: " +dept +"salary:: " +salary +"city:: " +city);
		    }
			    	
			    	System.out.println("read by empolyee");
			    
			    
			    
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
//**********************************************************************************************************
	public void ReadAll() throws SQLException {
		 Connection con= JdbcUtil.getConnection();
		 try {
			PreparedStatement ptst= con.prepareStatement("select*from employee");

	
			ResultSet rs=ptst.executeQuery();
			
		    while(rs.next()) {
		    	int id=rs.getInt(1);
		    	String name=rs.getString(2);
		    	String dept=rs.getString(3);
		    	long salary=rs.getLong(4);
		    	String city=rs.getString(5);
		    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +dept +"salary:: " +salary +"city:: " +city);
		    }
			    	
			    	System.out.println("read by empolyee");
			    
			    
			    
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
//***********************************************************************************************************************************	
	public void AndEmployee(String dept) throws SQLException {
		 Connection con= JdbcUtil.getConnection();
		 try {
				PreparedStatement ptst= con.prepareStatement("select*from employee where dept=? and salary>5000");
				   ptst.setString(1, dept);
		          
				   ResultSet rs=ptst.executeQuery();
				
			         while(rs.next()) {
			    	 int    id=rs.getInt(1);
			    	 String name=rs.getString(2);
			    	 String depta=rs.getString(3);
			    	 long   salary=rs.getLong(4);
			    	 String city=rs.getString(5);
			    	 
			    	 
			    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +depta +"salary:: " +salary +"city:: " +city);
			    }
				    	
				    	System.out.println("AND empolyee");
				    
				    
				    
			} catch (SQLException e) {
				e.printStackTrace();
			}finally {
				con.close();
			}
			 
			
			}
// ***************************************************************************************************************************************
	public void OREmployee(String dept1, String dept2) throws SQLException {
		 Connection con= JdbcUtil.getConnection();
		 try {
				PreparedStatement ptst= con.prepareStatement("select*from employee where dept=? or dept=?");
				     ptst.setString(1, dept1);
				     ptst.setString(2, dept2);
		          
				   ResultSet rs=ptst.executeQuery();
				
			         while(rs.next()) {
			    	 int    id=rs.getInt(1);
			    	 String name=rs.getString(2);
			    	 String depta=rs.getString(3);
			         long   salary=rs.getLong(4);
			    	 String city=rs.getString(5);
			    	 
			    	 
			    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +depta +"salary:: " +salary +"city:: " +city);
			    }
				    	
				    	System.out.println("OR empolyee");
				    
				    
				    
			} catch (SQLException e) {
				e.printStackTrace();
			}finally {
				con.close();
			}
	}
		 
//**************************************************************************************************************************
	public void BetwEmployee(long salary1,long salary2) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst=con.prepareStatement("select*from employee where salary between ? and ?");
			ptst.setLong(1, salary1);
			ptst.setLong(2, salary2);
			ResultSet rs=ptst.executeQuery();
			
	         while(rs.next()) {
	    	 int    id=rs.getInt(1);
	    	 String name=rs.getString(2);
	    	 String depta=rs.getString(3);
	         long   salary=rs.getLong(4);
	    	 String city=rs.getString(5);
	    	 
	    	 
	    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +depta +"salary:: " +salary +"city:: " +city);
	    }
		    	
		    	System.out.println("Bteween empolyee");
		    
		    
			
		} catch (SQLException e) {
	
			e.printStackTrace();
		}finally {
	con.close();
}
}
	
//*******************************************************************************************************************************
	public void RDeptEmployee(String dept)throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select*from employee where dept=?");
			ptst.setString(1, dept);
			ResultSet rs=ptst.executeQuery();
			
		    while(rs.next()) {
		    	int id=rs.getInt(1);
		    	String name=rs.getString(2);
		        long salary=rs.getLong(3);
		    	String city=rs.getString(4);
		    	System.out.println("id:: " +id +"name:: " +name +"dept:: " +dept +"salary:: " +salary +"city:: " +city);
		    }
			    	
			    	System.out.println("read by empolyee Dept");
			    
			    
			    
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
		
//***************************************************************************************************************************************	
	public void LikeEmployee(String name) throws SQLException {
		Connection con= JdbcUtil.getConnection();
	
		try {
			PreparedStatement ptst= con.prepareStatement(" select*from employee where name like ? ");
			ptst.setString(1, name);
			ResultSet rs=ptst.executeQuery();
			
		    while(rs.next()) {
		    	int id=rs.getInt(1);
		    	String namea=rs.getString(2);
		    	String dept=rs.getString(3);
		        long salary=rs.getLong(4);
		    	String city=rs.getString(5);
		    	System.out.println("id:: " +id +"   name:: " +namea +"  dept:: " +dept +"  salary:: " +salary +"  city:: " +city);
		    }
			    	
			    	System.out.println("like by empolyee Dept");
			    
			    
			    
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
		
//**********************************************************************************************************************************
	public void GrpEmployee() throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select dept, min(salary),max(salary),avg(salary),sum(salary),count(salary)from employee group by dept ");
	
			ResultSet rs=ptst.executeQuery();
			
		    while(rs.next()) {
		    	String dept=rs.getString(1);
		    	long minsalary=rs.getLong(2);
		    	long maxsalary=rs.getLong(3);
		    	double avgsalary=rs.getDouble(4);
		    	long sumsalary=rs.getLong(5);
		    	int countsalary=rs.getInt(6);
		    	System.out.println("dept:: "+dept+"minsal:: "+minsalary+"maxsal:: "+maxsalary+"avgsal:: "+avgsalary+"sumsal:: "+sumsalary+"countsal:: "+countsalary);
		    
		    }
			    	
			    	System.out.println("Group by empolyee Dept");
			    
			    
			    
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			con.close();
		}
		 
		
		}
	//**********************************************************************************************************************
	public void ASCDESCbyEmployee(String order) {
		Connection con=JdbcUtil.getConnection();
		PreparedStatement ptst=null;
		try {
			if(order.equals("asc")) {
				ptst=con.prepareStatement("select*from employee order by salary asc");
				
			}else {
				ptst=con.prepareCall("select*from employee order by salary desc");
				
			}
			ResultSet rs=ptst.executeQuery();
			while(rs.next()) {
				long sal =rs.getLong(4);
				System.out.println("salary:"+sal);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) throws SQLException {
		DynamicOperations dop=new DynamicOperations();
		//dop.SaveEmployee("Manu", "Php",100000,"Hyderabad");
		 // dop.UpdateEmployee("Santhosh","CRM");
		  //dop.DeleteEmployee(10);
		   // dop.ReadEmployee(2);
		   // dop.ReadAll();
		   // dop.AndEmployee("java");
		   //dop.OREmployee("java", "python");
		  // dop.BetwEmployee(10000, 50000);
		   //dop.RDeptEmployee("java");
		   // dop.LikeEmployee("%s%");
		    //  dop.GrpEmployee();
		     dop.ASCDESCbyEmployee("asc");
	}
}
	
	
	
	
	
	
	
	
	
	
	
	
	

	