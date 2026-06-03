package Doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Doctor_Insert {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password="Bhargavig@044";
		String sql="insert into doctor(did,dname,dspecialization) values (?,?,?)";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setInt(1, 5);
		st.setString(2,"Raksha");
		st.setString(3,"Junior doctor");
		int n=st.executeUpdate();
		System.out.println(n+" inserted successfully");
		st.close();
		con.close();

	}

}
