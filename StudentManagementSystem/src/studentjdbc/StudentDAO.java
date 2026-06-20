package studentjdbc;

import java.sql.*;
import java.util.*;

public class StudentDAO {
	   static Scanner scan=new Scanner(System.in);
       static void addStudent(Student s) {
    	   String query="insert into Student values(?,?,?,?,?,?)";
    	   try(Connection con=DBConnection.getConnection();
    		PreparedStatement ps=con.prepareStatement(query)){
    			ps.setInt(1,s.getId());
    			ps.setString(2,s.getName());
    			ps.setString(3,s.getBranch());
    			ps.setInt(4,s.getYear());
    			ps.setString(5,s.getEmail());
    			ps.setInt(6,s.getCgpa());
    			int rows=ps.executeUpdate();
    			System.out.println(rows+"rows effected");
    		}
    	   catch(SQLException e) {
    		   e.printStackTrace();
    	   }
    	   
       }
       static void viewStudent() {
    	   String query="select *from student";
    	   try(Connection con=DBConnection.getConnection();
    			   Statement s=con.createStatement()){
    		   ResultSet rs=s.executeQuery(query);
    		   while(rs.next()) {
    			   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6));
    		   }
    	   }
    	   catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void updateStudent() {
    	   String query="update Student set Name=? where Id=?";
    	   try(Connection con=DBConnection.getConnection();
    			   PreparedStatement ps=con.prepareStatement(query)){
    		   System.out.println("Enter Updated Name");
    		   String name=scan.next();
    		   ps.setString(1,name);
    		   System.out.println("Enter Id that has to update");
    		   int id=scan.nextInt();
    		   ps.setInt(2,id);
    		   int rows=ps.executeUpdate();
    		   System.out.println(rows+" rows effected");
    	   }catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void deleteStudent() {
    	   String query="delete from Student where Id=?";
    	   try(Connection con=DBConnection.getConnection();
    			   PreparedStatement ps=con.prepareStatement(query)){
    		   System.out.println("Enter Id that to delete");
    		   ps.setInt(1,scan.nextInt());
    		   int rows=ps.executeUpdate();
    		   System.out.println(rows+" rows effected");
    	   }catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void searchById() {
    	   String query="select * from Student where Id=?";
    	   try(Connection con=DBConnection.getConnection();
    			   PreparedStatement ps=con.prepareStatement(query)){
    		   System.out.println("Enter Id to Search");
    		   ps.setInt(1,scan.nextInt());
    		   ResultSet rs=ps.executeQuery();
    		   while(rs.next()) {
    			   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6));
    		   }
    	   }catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void searchByName() {
    	   String query="select * from Student where Name=?";
    	   try(Connection con=DBConnection.getConnection();
    			   PreparedStatement ps=con.prepareStatement(query)){
    		   System.out.println("Enter Name to Search");
    		   ps.setString(1,scan.next());
    		   ResultSet rs=ps.executeQuery();
    		   while(rs.next()) {
    			   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6));
    		   }
    	   }catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void displayTop5() {
    	   String query="select *from student order by Cgpa Asc LIMIT 5";
    	   try(Connection con=DBConnection.getConnection();
    			   Statement s=con.createStatement()){
    		   ResultSet rs=s.executeQuery(query);
    		   while(rs.next()) {
    			   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6));
    		   }
    	   }
    	   catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
       static void displayBranchWise() {
    	   String query="select * from Student where Branch=?";
    	   try(Connection con=DBConnection.getConnection();
    			   PreparedStatement ps=con.prepareStatement(query)){
    		   System.out.println("Enter brach");
    		   String branch=scan.next();
    		   ps.setString(1, branch);
    		   ResultSet rs=ps.executeQuery();
    		   while(rs.next()) {
    			   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6));
    		   }
    	   }
    	   catch(SQLException e) {
    		   e.printStackTrace();
    	   }
       }
}
