package siakad_pbo;

import java.sql.*;

public class DBConnection {
    public Connection getConnection() {
        Connection con = null;
        try {
            // Menghubungkan ke database bernama "pbo" di XAMPP
            con = DriverManager.getConnection("jdbc:mysql://localhost/pbo", "root", "");
        } catch (SQLException ex) {
            System.out.println("Koneksi Gagal: " + ex.getMessage());
        }
        return con;
    }
}