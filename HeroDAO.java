import java.sql.*;
import java.util.ArrayList;

public class HeroDAO {

    private Connection conn;

    public HeroDAO(Connection conn) {
        this.conn = conn;
    }

    // INSERT HERO
    public void tambahHero(String nama, int level) {
        String sql = "INSERT INTO hero(nama, level) VALUES(?, ?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);

            // ? pertama diisi nama hero
            stmt.setString(1, nama);

            // ? kedua diisi level hero
            stmt.setInt(2, level);

            stmt.executeUpdate();
            System.out.println("Hero berhasil ditambahkan!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE HERO
    public void updateLevel(int id_target, int level_baru) {

        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try {

            PreparedStatement stmt = conn.prepareStatement(sql);

            // ? pertama diisi dengan level baru
            stmt.setInt(1, level_baru);

            // ? kedua diisi dengan ID hero yang akan diupdate
            stmt.setInt(2, id_target);

            int hasil = stmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Level hero berhasil diupdate!");
            } else {
                System.out.println("Hero tidak ditemukan!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE HERO
    public void hapusHero(int id_target) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try {

            PreparedStatement stmt = conn.prepareStatement(sql);

            // ? diisi dengan ID hero yang akan dihapus
            stmt.setInt(1, id_target);

            int hasil = stmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Hero berhasil dihapus!");
            } else {
                System.out.println("Hero tidak ditemukan!");
            }

        
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Hero> ambilSemuaHero() {

    ArrayList<Hero> daftarHero = new ArrayList<>();

    String sql = "SELECT * FROM hero";

    try {

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {

            Hero hero = new Hero();

            hero.setId(rs.getInt("id"));
            hero.setNama(rs.getString("nama"));
            hero.setLevel(rs.getInt("level"));

            daftarHero.add(hero);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return daftarHero;
}

}