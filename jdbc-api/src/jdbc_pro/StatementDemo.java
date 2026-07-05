package jdbc_pro;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo {

	public static void main(String[] args) {
		String sql = "insert into cust values(13,'Charu','Pune')";
		
		try {
			Connection conn=JdbcFactory.getConnection();
			//creating statement to execute hard-coded query
			
			Statement stmt= conn.createStatement();
			//Performing DMl Operations
			stmt.executeUpdate(sql);
			System.out.println("Record Inserted");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
