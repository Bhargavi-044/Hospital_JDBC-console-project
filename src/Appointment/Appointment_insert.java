package Appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Appointment_insert {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password="Bhargavig@044";
		String sql="insert into appointment(aid,adate,did,pid) values (?,?,?,?)";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setInt(1, 3);
		st.setString(2,"06-06-2026");
		st.setInt(3,1);
		st.setInt(4,4);
		int n=st.executeUpdate();
		System.out.println(n+" inserted successfully");
		st.close();
		con.close();

	}

}
