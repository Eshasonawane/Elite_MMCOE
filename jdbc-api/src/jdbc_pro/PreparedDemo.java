package jdbc_pro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedDemo {

	public static void main(String[] args) {
		//? is a place holder
		String sql="insert into cust values(?,?,?)";
		
		try {
			Connection conn=JdbcFactory.getConnection();
			
			//Creating statements to execute queries with params
			PreparedStatement stmt=conn.prepareStatement(sql);
			
			
			//replacing place-holders with command line args
			stmt.setInt(1, Integer.parseInt(args[0]));
			stmt.setString(2, args[1]);
			stmt.setString(3, args[2]);
			stmt.executeUpdate();
			System.out.println("Records Inserted");
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
