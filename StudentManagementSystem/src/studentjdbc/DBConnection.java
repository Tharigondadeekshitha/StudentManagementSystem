package studentjdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	static String url="jdbc:mysql://localhost:3306/StudentManagementSystem";
	static String username="root";
	static String password="Deekshitha@414";
    public static Connection getConnection() {
 	   try {
 		   return (DriverManager.getConnection(url,username,password));
 	   }
 	   catch(Exception e) {
 		   e.printStackTrace();
 	   }
 	   return null;
    }
}
