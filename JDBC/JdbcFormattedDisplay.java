import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class JdbcFormattedDisplay{
	public static void main(String args[]) throws Exception{
		Connection con = null;
		Statement stmt = null;
		try{
			// step 1 Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//step 2 Get connection
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","V@nshika22");
			System.out.println("connected" + con);
			// step 3 get statement object
			stmt = con.createStatement();
			System.out.println("Statement created " + stmt);
			//step 4 Execute query
			String sql1 = "select * from student";
			ResultSet rs = stmt.executeQuery(sql1);
			System.out.printf("%-5s %-15s %-10s\n", "ID", "NAME", "MARKS");
			System.out.println("____________________________________");
			while(rs.next()){
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int marks = rs.getInt("marks");
				System.out.printf("%-5d %-15s %-10d\n", id, name, marks);
			}
		}catch(ClassNotFoundException e){
			System.out.println("Driver not load error: " + e.getMessage());
		}
		catch(SQLException e){
			System.out.println("DB error: " + e.getMessage());
		}
		catch(Exception e){
			System.out.println("Error: " + e.getMessage());
		}
		finally{
			if(con != null){
				try{
					con.close();
					System.out.println("Disconnected" + con);
				}catch(SQLException e){
					System.out.println("Disconnection error: " + e.getMessage());
				}
			}
			
		}
	}
}