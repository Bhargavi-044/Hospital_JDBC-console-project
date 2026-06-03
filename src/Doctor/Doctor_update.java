package Doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Doctor_update {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password ="Bhargavig@044";
		String sql="update doctor set dname=? where did=?";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setString(1,"Ravi");
		st.setInt(2, 3);
		int res=st.executeUpdate();
		System.out.println(res+" updated successfully");
		
		st.close();
		con.close();


	}

}
