package Appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Appointment_fetch {
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password ="Bhargavig@044";
		String sql="select * from appointment";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		ResultSet res=st.executeQuery();
		while(res.next())
			System.out.println(res.getInt(1)+" "+res.getString(2)+" "+res.getInt(3)+" "+res.getInt(4));
		st.close();
		con.close();
	}

}
