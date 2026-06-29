import java.sql.Connection;
import java.util.ArrayList;

public class MainApp {

    public static void main(String[] args) {

        Connection conn = Koneksi.getConnection();

        HeroDAO heroDAO = new HeroDAO(conn);

        // Update hero ID 1 menjadi level 100
        heroDAO.updateLevel(1, 100);

        // Hapus hero ID 2
        heroDAO.hapusHero(2);

        // Tampilkan semua hero
        ArrayList<Hero> daftarHero = heroDAO.ambilSemuaHero();

        for (Hero h : daftarHero) {
            System.out.println(
                    h.getId() + " - "
                    + h.getNama() + " - Level "
                    + h.getLevel());
        }
    }
}