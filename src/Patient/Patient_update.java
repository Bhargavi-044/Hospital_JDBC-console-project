package Patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Patient_update {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password ="Bhargavig@044";
		String sql="update patient set pname=?,pdisease=? where pid=?";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setString(1,"Ranjith");
		st.setString(2,"alergy");
		st.setInt(3, 1);
		int res=st.executeUpdate();
		System.out.println(res+" updated successfully");
		
		st.close();
		con.close();

	}

}
