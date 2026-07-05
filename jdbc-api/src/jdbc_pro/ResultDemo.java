package jdbc_pro;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;



public class ResultDemo {

	public static void main(String[] args) {
		 
		String sql="Select * from cust";
		
		try {
			Connection conn= JdbcFactory.getConnection();
			Statement stmt=conn.createStatement();
			
			//Excuting the DQL operation and getting Reult into Result set
			
			ResultSet rs=stmt.executeQuery(sql);
			//resultset is used to set pointer before the record (0) position
//			while(rs.next())
//			{
//				System.out.println(rs.getInt(1)+" , "+rs.getString(2)+" , "+rs.getString(3));
//				System.out.println(rs.getInt("cid")+" , "+rs.getString(2)+" , "+rs.getString(3));
//				System.out.println(rs.getString(1)+" , "+rs.getString(2)+" , "+rs.getString(3));
				
				//if we do not remenber the column no and names
				//Result meta data had the column name no etc all the information
				
//			}
			ResultSetMetaData data = rs.getMetaData();
			System.out.println(data.getColumnCount());
			while(rs.next())
			{
				for(int c=1;c<=data.getColumnCount();c++)
				{
					System.out.print(rs.getString(c)+" ,");
				}
				System.out.println();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
