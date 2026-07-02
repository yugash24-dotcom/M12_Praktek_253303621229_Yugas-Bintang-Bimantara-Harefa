import java.sql.*;
import java.util.ArrayList;

public class HeroDAO {

    // Variabel koneksi database
    private Connection conn;

    // Constructor koneksi database
    public HeroDAO() {

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL Database
            String url = "jdbc:mysql://localhost:3306/db_game";

            // Username & Password MySQL
            String user = "root";
            String pass = "";

            // Membuat koneksi
            conn = DriverManager.getConnection(url, user, pass);

            System.out.println("Koneksi Database Berhasil!");

        } catch (Exception e) {

            System.out.println("Koneksi Database Gagal!");
            e.printStackTrace();
        }
    }

    // =========================
    // METHOD UPDATE
    // =========================
    public void updateLevel(int id_target, int level_baru) {

        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try {

            PreparedStatement pst = conn.prepareStatement(sql);

            // Mengisi parameter sesuai urutan tanda ?
            pst.setInt(1, level_baru);
            pst.setInt(2, id_target);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {

                System.out.println("Level Hero berhasil diupdate!");

            } else {

                System.out.println("Hero tidak ditemukan!");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // =========================
    // METHOD DELETE
    // =========================
    public void hapusHero(int id_target) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try {

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setInt(1, id_target);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {

                System.out.println("Hero berhasil dihapus!");

            } else {

                System.out.println("Hero tidak ditemukan!");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // =========================
    // METHOD READ
    // =========================
    public ArrayList<Hero> ambilSemuaHero() {

        ArrayList<Hero> listHero = new ArrayList<>();

        String sql = "SELECT * FROM hero";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Hero h = new Hero(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getInt("level"));

                listHero.add(h);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return listHero;
    }
}