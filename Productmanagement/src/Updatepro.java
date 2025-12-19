import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Updatepro {
	public static void update () throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/nirupama";
		String username ="root";
		String password ="1234";
		String query = "update cus set cusname = 'iphone'where cusid=107";
		Connection con =DriverManager.getConnection(url,username,password);
		PreparedStatement pst =con.prepareStatement(query);
		pst.executeUpdate();
		con.close();
	}
	public static void main(String[] args) throws Exception {
		update();
		
	}

}
