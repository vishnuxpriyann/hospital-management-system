/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hosptialmanagementsystem;

/**
 *
 * @author 269053
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    public static Connection connect() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital_db",
                    "root",
                    ""
            );

            System.out.println("Database Connected");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
        }

        return con;
    }
    public static void main(String [] args){
        
    }
}

