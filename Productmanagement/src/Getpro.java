import java.sql.*;
public class Getpro {
	public static void delete() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/nirupama";
		String username ="root";
		String password ="1234";
		String query = "select * from cus";
		Connection con =DriverManager.getConnection(url,username,password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		while(rs.next()) {
		System.out.println("cusid :"+ rs.getInt(1));
		System.out.println("cusname : "+rs.getString(2));
		}
		con.close();
	}
	public static void main(String[] args) throws Exception {
            delete();
		
	}


}
