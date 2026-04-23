package koneksi;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private Connection koneksi;

    public Connection connect(){
        try {
            // panggil driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver berhasil dipanggil");

            // koneksi ke database
            String url = "jdbc:mysql://localhost/penjualan";
            koneksi = DriverManager.getConnection(url, "root", "");

            System.out.println("Koneksi database berhasil");

        } catch (ClassNotFoundException ex) {
            System.out.println("Driver tidak ditemukan: " + ex);
        } catch (SQLException ex) {
            System.out.println("Koneksi gagal: " + ex);
        }

        return koneksi;
    }
}