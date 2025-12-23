package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Beans.AdminBean;
import DBInfo.DBConnection;

public class RegisterDAO {

	public static void main(String[] args) {
		

	}
	public int insert(AdminBean ab) {
		int k=0;
		try {
			Connection con=DBConnection.getConnection();//BookManagement
			PreparedStatement ps=con.prepareStatement("insert into AdminLogin values(?,?,?,?,?,?)");
			ps.setString(1, ab.getName());
			ps.setString(2, ab.getPass());
			ps.setString(3, ab.getfName());
			ps.setString(4, ab.getlName());
			ps.setString(5, ab.getMail());
			ps.setLong(6, ab.getPhone());
			k=ps.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return k;
	}

}
