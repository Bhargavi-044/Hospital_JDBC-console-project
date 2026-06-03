package Patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Patient_delete {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password ="Bhargavig@044";
		String sql="delete from patient where pid=?";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setInt(1, 5);
		int res=st.executeUpdate();
		System.out.println(res+" deleted successfully");
		
		st.close();
		con.close();


	}

}
