/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalps;

/**
 *
 * @author enzox
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiDB {
     private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                koneksi db = new koneksi(); // ambil dari database.ini
                String driver = db.SettingPanel("DBDriver");
                String url = db.SettingPanel("DBDatabase");
                String user = db.SettingPanel("DBUsername");
                String pass = db.SettingPanel("DBPassword");

                Class.forName(driver);
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("✅ Koneksi berhasil.");
            } catch (Exception e) {
                System.err.println("❌ Koneksi gagal: " + e.getMessage());
            }
        }
        return conn;
    }

    public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                conn = null;
                System.out.println("🔒 Koneksi ditutup.");
            }
        } catch (Exception e) {
            System.err.println("❌ Gagal menutup koneksi: " + e.getMessage());
        }
    }
}
