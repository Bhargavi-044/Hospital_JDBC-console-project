package Appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Appointment_update {
	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password ="Bhargavig@044";
		String sql="update appointment set adate=? where aid=?";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setString(1,"07-06-2026");
		st.setInt(2, 1);
		int res=st.executeUpdate();
		System.out.println(res+" updated successfully");
		
		st.close();
		con.close();

}
}
