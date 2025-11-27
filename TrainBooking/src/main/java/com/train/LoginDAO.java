package com.train;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {
	public UserBean checkLogin(String uname, String pwd) {
		UserBean ub = null;
		try {
			Connection con = DBconnect.connect();

			PreparedStatement pstmt = con.prepareStatement("select * from validation where username=? and password=?");
			pstmt.setString(1, uname);
			pstmt.setString(2, pwd);
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				ub = new UserBean();
				ub.setUsername(rs.getString(1));
				ub.setPassword(rs.getString(2));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ub;
	}

}
