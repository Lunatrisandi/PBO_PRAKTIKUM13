import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AppViewGUI extends JFrame {
    
    // ==========================================
    // 1. DEKLARASI VARIABEL DI LUAR METHOD (GLOBAL)
    // ==========================================
    private JTextField txtNama, txtKekuatan; // Disesuaikan dengan properti 'kekuatan' di DAO
    private JButton btnSimpan, btnHapus;
    private JTable tableHero;
    private DefaultTableModel tableModel;
    private HeroDAO heroDAO; 

    // 2. CONSTRUCTOR
    public AppViewGUI() {
        // Inisialisasi objek DAO
        heroDAO = new HeroDAO(); 
        
        setTitle("Aplikasi Data Hero - Guild Management");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panggil method untuk merakit UI
        buildUI();
        
        // Panggil data awal dari database saat aplikasi terbuka
        loadDataTabel();
    }

    // 3. METHOD UNTUK MEMBUAT UI
    private void buildUI() {
        JPanel panelInput = new JPanel();
        
        txtNama = new JTextField(15);
        txtKekuatan = new JTextField(5); // Mengganti nama variabel agar sinkron
        btnSimpan = new JButton("Simpan");
        btnHapus = new JButton("Hapus Data"); // Tombol Misi 13

        panelInput.add(new JLabel("Nama:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Kekuatan:"));
        panelInput.add(txtKekuatan);
        panelInput.add(btnSimpan);
        panelInput.add(btnHapus);

        // Judul kolom disesuaikan dengan database kamu
        String[] kolom = {"ID", "Nama", "Kekuatan"};
        tableModel = new DefaultTableModel(kolom, 0); 
        tableHero = new JTable(tableModel); 
        JScrollPane scrollPane = new JScrollPane(tableHero);

        // Masukkan komponen ke Frame
        add(panelInput, "North");
        add(scrollPane, "Center");

        // LISTENER SIMPAN
        btnSimpan.addActionListener(e -> {
            String nama = txtNama.getText();
            int kekuatan = Integer.parseInt(txtKekuatan.getText());
            
            // Menggunakan no-arg constructor + setter agar aman dan fleksibel
            Hero hBaru = new Hero(); 
            hBaru.setNama(nama);
            hBaru.setKekuatan(kekuatan);
            
            heroDAO.simpanPahlawan(hBaru); 
            
            loadDataTabel(); // Refresh tabel setelah input baru
            txtNama.setText("");
            txtKekuatan.setText("");
        });

        // LISTENER HAPUS (Misi 13)
        btnHapus.addActionListener(e -> {
            int selectedRow = tableHero.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris yang mau dihapus dulu!");
            } else {
                // SYARAT MUTLAK: Proses konversi Object ke int via String (.toString -> parseInt)
                // Nilai dari getValueAt() bertipe Object, diubah dulu menjadi String lewat .toString() 
                // baru kemudian diconvert ke tipe primitif int menggunakan Integer.parseInt().
                int idTarget = Integer.parseInt(tableHero.getValueAt(selectedRow, 0).toString());
                
                heroDAO.hapusHero(idTarget); // Eksekusi hapus di database via DAO
                loadDataTabel(); // Real-time sync: Render ulang isi JTable langsung dari DB
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus dari Database!");
            }
        });
    }

    // 4. METHOD LOAD DATA
    private void loadDataTabel() {
        tableModel.setRowCount(0); // Kosongkan tabel sebelum di-load ulang
        List<Hero> daftarData = heroDAO.ambilSemuaHero(); // Mengambil list dari database
        
        for (Hero h : daftarData) {
            // Sinkron dengan HeroDAO yang memakai h.getKekuatan()
            Object[] barisTabel = {h.getId(), h.getNama(), h.getKekuatan()}; 
            tableModel.addRow(barisTabel);
        }
    }

    // 5. MAIN METHOD
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AppViewGUI().setVisible(true);
        });
    }
}