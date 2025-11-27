package com.train;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnect {
	private static Connection con = null;

	private DBconnect() {
	}

	static {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			con = DriverManager.getConnection(DbInfo.dbUrl, DbInfo.dbUName, DbInfo.dbUPwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection connect() {
		return con;
	}
}