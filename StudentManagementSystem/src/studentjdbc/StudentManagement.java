package studentjdbc;
import java.sql.*;
import java.util.Scanner;

//import myjdbc.Employee;
//import myjdbc.EmployeeDAO;

public class StudentManagement {
	   public static void main(String[] args) {
		   Connection con=DBConnection.getConnection();
		   if(con!=null)
			   System.out.println("Connection established");
		   else
			   System.out.println("Connection failed");
	   Scanner scan=new Scanner(System.in);
	   int i;
	   do {
			System.out.print("Enter\n1:To Insert\n2:To View\n3:To update\n4:To Delete\n5:To SerchById\n");
			System.out.print("6:To SearchByName\n7:To DisplayTop5\n8:To DisplayBranchWise");
			int choice=scan.nextInt();
			switch(choice){
				case 1:System.out.println("enter id");
				       int id=scan.nextInt();
				       System.out.println("enter name");
				       String name=scan.next();
				       System.out.println("enter Branch");
				       String branch=scan.next();
				       System.out.println("enter Year");
				       int year=scan.nextInt();
				       System.out.println("enter Email");
				       String email=scan.next();
				       System.out.println("enter Cgpa");
				       int Cgpa=scan.nextInt();
					   Student emp=new Student(id,name,branch,year,email,Cgpa);
					   StudentDAO.addStudent(emp);
					   break;
				case 2:StudentDAO.viewStudent();
				       break;
				case 3:StudentDAO.updateStudent();
				       break;
				case 4:StudentDAO.deleteStudent();
				       break;
				case 5:StudentDAO.searchById();
				       break;
				case 6:StudentDAO.searchByName();
			           break;
				case 7:StudentDAO.displayTop5();
			           break;
				case 8:StudentDAO.displayBranchWise();
		               break;       
				default:System.out.println("Invalid choice");
			}
			System.out.println("Enter 0:EXIT\n1:AGAIN\n");
			i=scan.nextInt();
			}while(i==1);
      }
}
