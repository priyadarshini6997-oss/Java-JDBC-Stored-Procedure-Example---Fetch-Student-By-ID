package in.co;
import java.sql.*;

public class JDBCAssign {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/jdbc1DB";
		String username = "root";
		String password = "Priyadarshini!1";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			CallableStatement cs = con.prepareCall("{call getStudentById(?)}");
			
			cs.setInt(1,101);
			
			ResultSet rs = cs.executeQuery();
			
			if(rs.next()) {
				System.out.println("ID: "+rs.getInt("id"));
				System.out.println("Name: "+rs.getInt("name"));
				System.out.println("Marks: "+rs.getInt("marks"));
				
			}else {
				System.out.println("Student NOT found");
			}
			rs.close();
			cs.close();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
