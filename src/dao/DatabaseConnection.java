package dao;

import config.ConfigLoader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() {
    	try {
    		return DriverManager.getConnection(
    					ConfigLoader.getDBUrl(),
    					ConfigLoader.getDBUser(),
    					ConfigLoader.getDBPassword()
    				);
    	}catch(Exception e) {
    		e.printStackTrace();
    		return null;
    	}
    }
}