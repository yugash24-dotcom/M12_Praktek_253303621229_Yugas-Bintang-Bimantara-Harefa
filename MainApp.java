import java.util.ArrayList;

public class MainApp {

    public static void main(String[] args) {

        // Membuat objek DAO
        HeroDAO dao = new HeroDAO();

        // =========================
        // TAMPILKAN DATA AWAL
        // =========================
        System.out.println("=== DATA HERO AWAL ===");

        ArrayList<Hero> dataAwal = dao.ambilSemuaHero();

        for (Hero h : dataAwal) {

            System.out.println(
                    "ID : " + h.getId() +
                            " | Nama : " + h.getNama() +
                            " | Level : " + h.getLevel());
        }

        // =========================
        // UPDATE HERO
        // =========================
        System.out.println("\n=== UPDATE HERO ===");

        dao.updateLevel(1, 100);

        // =========================
        // DELETE HERO
        // =========================
        System.out.println("\n=== DELETE HERO ===");

        dao.hapusHero(2);

        // =========================
        // TAMPILKAN DATA TERBARU
        // =========================
        System.out.println("\n=== DATA HERO TERBARU ===");

        ArrayList<Hero> dataBaru = dao.ambilSemuaHero();

        for (Hero h : dataBaru) {

            System.out.println(
                    "ID : " + h.getId() +
                            " | Nama : " + h.getNama() +
                            " | Level : " + h.getLevel());
        }
    }
}