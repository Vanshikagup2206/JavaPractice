import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class JdbcInsertAndCount{
	public static void main(String args[]) throws Exception{
		Connection con = null;
		Statement stmt = null;
		PreparedStatement ps = null;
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
			
			String sql1 = "insert into student(id,name,marks) values (?,?,?)";
			ps = con.prepareStatement(sql1);
			ps.setInt(1,101);
			ps.setString(2,"Radhika");
			ps.setInt(3,50);
			
			String sql2 = "select count(*) from student";
			ResultSet rsCount = stmt.executeQuery(sql2);
			while(rsCount.next()){
				int total = rsCount.getInt("count(*)");
				System.out.println("Count: " + total);
			}
			
			int rowInserted = ps.executeUpdate();
			if(rowInserted > 0){
				System.out.println("Data inserted successfully");
			}else{
				System.out.println("Insert failed");
			}
			String sql3 = "select * from student";
			ResultSet rs = stmt.executeQuery(sql3);
			while(rs.next()){
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int marks = rs.getInt("marks");
				Timestamp created_at = rs.getTimestamp("created_at");
				System.out.println(id + ", " + name + ", " + marks + ", " + created_at);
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