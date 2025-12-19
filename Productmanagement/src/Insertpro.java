import java.sql.*;
public class Insertpro {
public static void insert() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/nirupama";
		String username ="root";
		String password ="1234";
		String query = "insert into cus values (?,?)";
		Connection con =DriverManager.getConnection(url,username,password);
		PreparedStatement pst =con.prepareStatement(query);
		pst.setInt(1, 107);
		pst.setString(2,"oppo");
		pst.executeUpdate();
		con.close();
	}
	public static void main(String[] args) throws Exception {
		insert();
		
	}

}
