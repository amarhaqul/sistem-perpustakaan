/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
import javax.swing.AbstractAction.*;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class Koneksi_db {
    public static java.sql.Connection conn;
    public static void openConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/amar_uas";
            conn = DriverManager.getConnection(url,"root","");
        } catch (ClassNotFoundException e) {       
        } catch (java.sql.SQLException e)  {
            JOptionPane.showMessageDialog(null,e);
        } 
    }
    public static java.sql.Connection getConnection(){
        return conn;
    }
}
