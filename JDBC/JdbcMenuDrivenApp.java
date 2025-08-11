import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Scanner;

public class JdbcMenuDrivenApp{
	public static void main(String args[]) throws Exception{
		Connection con = null;
		Statement stmt = null;
		PreparedStatement ps = null;
		Scanner sc = new Scanner(System.in);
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
			
			System.out.println("Make a choice (1,2,3): ");
			System.out.println("1: Insert student");
			System.out.println("2: Display student");
			System.out.println("3: Exit");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1:
				String sql1 = "insert into student(id,name,marks) values (?,?,?)";
				System.out.println("Enter no of records you want to enter: ");
				int n = sc.nextInt();
			
				for(int i = 0; i<n; i++){
					ps = con.prepareStatement(sql1);
					System.out.println("Enter id: ");
					int id = sc.nextInt();
					ps.setInt(1,id);
					System.out.println("Enter name: ");
					String name = sc.next();
					ps.setString(2,name);
					System.out.println("Enter marks: ");
					int marks = sc.nextInt();
					ps.setInt(3,marks);
				
					int rowInserted = ps.executeUpdate();
					if(rowInserted > 0){
						System.out.println("Data inserted successfully");
					}else{
						System.out.println("Insert failed");
					}
				}
				break;
				
				case 2:
				String sql2 = "select * from student";
				ResultSet rs = stmt.executeQuery(sql2);

				System.out.println("+-----+-----------------+--------+-----------------------+");
				System.out.printf("| %-3s | %-15s | %-6s | %-19s   |\n", "ID", "Name", "Marks", "CREATED_AT");
				System.out.println("+-----+-----------------+--------+-----------------------+");

				while(rs.next()) {
					int id = rs.getInt("id");
					String name = rs.getString("name");
					int marks = rs.getInt("marks");
					Timestamp created_at = rs.getTimestamp("created_at");
					System.out.printf("| %-3d | %-15s | %-6d | %-19s |\n", id, name, marks, created_at.toString());
				}

				System.out.println("+-----+-----------------+--------+-----------------------+");
				break;

				case 3:
				System.exit(0);
				break;
				
				default:
				System.out.println("Invalid input");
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