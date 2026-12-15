package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection koneksi;

    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/UAS_241011750083?useSSL=false&serverTimezone=Asia/Jakarta";
                String user = "root";
                String pass = "";
                
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, pass);
            } catch (ClassNotFoundException | SQLException e) {
                JOptionPane.showMessageDialog(null, 
                    "Koneksi ke database UAS_241011750083 gagal!\nPastikan MySQL di Laragon aktif.\nDetail: " + e.getMessage(), 
                    "Error Koneksi Database", JOptionPane.ERROR_MESSAGE);
            }
        }
        return koneksi;
    }
}