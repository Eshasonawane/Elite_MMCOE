package jdbc_pro;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TransactionDemo {

	public static void main(String[] args) {
		String sql1="insert into cust values(15,'Nik','Noida')";
		String sql2="update cust set city='Madurai' where cid=12";
		String sql3="delete from cust where cid=14";
		Connection conn=null;
		try {
			conn=JdbcFactory.getConnection();
			conn.setAutoCommit(false); //turning off auto-commit
			
			Statement st=conn.createStatement();
			//Adding all 3 queries as a batch
			st.addBatch(sql1);
			st.addBatch(sql2);
			st.addBatch(sql3);
			
			//Executing batch of 3 DML queries
			st.executeBatch();
			//Everyting goes fine the commititng the transaction
			conn.commit();
			System.out.println("Transaction completed");
		} catch (SQLException e) {
			System.out.println("Transaction Failed");
			
			try {
				conn.rollback();
			} catch (SQLException e1) {
				
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		
	}
}
