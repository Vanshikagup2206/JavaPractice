import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;

public class ConnectionTest{
	public static void main(String args[]) throws Exception{
		Connection con = null;
		Statement stmt = null;
		// step 1 Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//step 2 Get connection
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","V@nshika22");
		System.out.println("connected" + con);
		// step 3 get statement object
		stmt = con.createStatement();
		System.out.println("Statement created " + stmt);
		con.close();
		System.out.println("Disconnected" + con);
	}
}