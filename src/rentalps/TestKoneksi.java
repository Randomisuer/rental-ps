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

public class TestKoneksi {
      public static void main(String[] args) {
        try {
            koneksi db = new koneksi();
            String driver = db.SettingPanel("DBDriver");
            String database = db.SettingPanel("DBDatabase");
            String user = db.SettingPanel("DBUsername");
            String pass = db.SettingPanel("DBPassword");

            Class.forName(driver);
            Connection con = DriverManager.getConnection(database, user, pass);
            System.out.println("✅ Koneksi berhasil ke database!");
            con.close();
        } catch (Exception e) {
            System.out.println("❌ Koneksi gagal:");
            e.printStackTrace();
        }
    }
}
