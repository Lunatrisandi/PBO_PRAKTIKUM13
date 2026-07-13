import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {
    
    // 1. Method untuk MENYIMPAN (Insert) objek Hero ke Database
    public void simpanPahlawan(Hero h) {
        String sql = "INSERT INTO hero (nama, kekuatan) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            pst.setString(1, h.getNama()); 
            pst.setInt(2, h.getKekuatan()); 
            
            pst.executeUpdate();
            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");
            
        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // 2. Method untuk MEMBACA (Select) semua isi tabel dari Database
    public List<Hero> ambilSemuaHero() {
        List<Hero> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero"; 

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Hero h = new Hero();
                h.setId(rs.getInt("id"));       
                h.setNama(rs.getString("nama"));  
                h.setKekuatan(rs.getInt("kekuatan")); 
                
                daftarHero.add(h); 
            }
        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }
        return daftarHero;  
    }

    // ==================== TAMBAHAN BARU MISI 12 DI SINI ====================

    // 3. Method untuk MENGEDIT (Update) tingkat kekuatan Hero berdasarkan ID
    public void updateLevel(int id_target, int level_baru) {
        String sql = "UPDATE hero SET kekuatan = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            // SYARAT MUTLAK: Penjelasan isi tanda tanya (?)
            pst.setInt(1, level_baru); // ? ke-1 (indeks 1) diisi dengan nilai kekuatan/level baru
            pst.setInt(2, id_target);  // ? ke-2 (indeks 2) diisi dengan ID hero yang ingin diubah
            
            int rowsUpdated = pst.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("SUKSES: Hero dengan ID " + id_target + " berhasil naik level menjadi " + level_baru + "!");
            } else {
                System.out.println("PERINGATAN: Hero dengan ID " + id_target + " tidak ditemukan.");
            }
            
        } catch (SQLException e) {
            System.out.println("GAGAL UPDATE: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // 4. Method untuk MENGHAPUS (Delete) Hero dari database berdasarkan ID
    public void hapusHero(int id_target) {
        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            // SYARAT MUTLAK: Penjelasan isi tanda tanya (?)
            pst.setInt(1, id_target); // ? ke-1 (indeks 1) diisi dengan ID hero yang akan dihapus dari DB
            
            int rowsDeleted = pst.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("SUKSES: Hero dengan ID " + id_target + " telah diberhentikan dari Guild!");
            } else {
                System.out.println("PERINGATAN: Hero dengan ID " + id_target + " tidak ditemukan.");
            }
            
        } catch (SQLException e) {
            System.out.println("GAGAL HAPUS: Terjadi Error SQL - " + e.getMessage());
        }
    }

} // <--- Ini adalah kurung penutup terakhir milik class HeroDAO