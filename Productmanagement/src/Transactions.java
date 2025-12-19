import java.sql.*;
public class Transactions {
	public static void main(String[] args) throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/nirupama";
		String username ="root";
		String password ="1234";
		
		
		Connection con =DriverManager.getConnection(url,username,password);
		try {
			con.setAutoCommit(false);
		
		Statement st =con.createStatement();
		st.executeUpdate("insert into cus values (108, 'iphonepro')");
		st.executeUpdate("update cus set cusname='iphonepromax' where cusid = 108");
		con.commit();
		System.out.println("Transaction successfull");
		}catch(Exception e) {
			con.rollback();
			System.out.println("Transaction failed");
		}
	con.close();
		
	}


}
