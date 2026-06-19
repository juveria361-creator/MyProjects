package com.managestudent.JDBC.repositry;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {

    private static final String URL ="jdbc:oracle:thin:@localhost:1521/orcl";
    private static final String Username ="manageStudent";
    private static final String Password ="developer#123";

    public static Connection getConnection(){
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            con = DriverManager.getConnection(URL,Username,Password);
            System.out.println("Database connected sucessfully");

        }catch (Exception e){
            System.out.println(e);
        }
        return con;
    }
}
