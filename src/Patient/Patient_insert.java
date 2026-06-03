package Patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Patient_insert {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/hospital";
		String username="root";
		String password="Bhargavig@044";
		String sql="insert into patient(pid,pname,pdisease) values (?,?,?)";
		Connection con=DriverManager.getConnection(url,username,password);
		PreparedStatement st = con.prepareStatement(sql);
		st.setInt(1, 5);
		st.setString(2,"sweety");
		st.setString(3,"fever");
		int n=st.executeUpdate();
		System.out.println(n+" inserted successfully");
		st.close();
		con.close();

	}

}
