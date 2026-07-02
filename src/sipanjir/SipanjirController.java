package sipanjir;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class SipanjirController {
    private SipanjirMobileView view;
    private LlmApiService aiService;
    // Polymorphism & ArrayList untuk menyimpan data
    private ArrayList<LaporanBencana> daftarLaporan; 

    public SipanjirController(SipanjirMobileView view, LlmApiService aiService) {
        this.view = view;
        this.aiService = aiService;
        this.daftarLaporan = new ArrayList<>();

        // Hubungkan Event Listener Tombol Simpan
        this.view.btnSimpan.addActionListener(e -> prosesSimpanManual());

        // Hubungkan Event Listener Tombol AI
        this.view.btnAiExtract.addActionListener(e -> prosesInputAI());
        
        bersihkanForm();
    }

    private void prosesSimpanManual() {
        try {
        String id = view.txtId.getText();
        String lokasi = view.txtLokasi.getText();
        
        // 1. Ditambahkan .trim() untuk membuang spasi gaib yang tidak terlihat di layar
        double tinggi = Double.parseDouble(view.txtKetinggian.getText().trim());
        String tgl = view.txtTanggal.getText();

        LaporanBanjir laporanBaru = new LaporanBanjir(id, lokasi, tgl, tinggi);

        if (laporanBaru.validasiKelengkapan()) {
            daftarLaporan.add(laporanBaru); // <-- Sering eror di sini jika ArrayList belum di-new
            updateTabelUI();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data tidak valid!");
        }
        
        } catch (NumberFormatException nfe) {
            // KHUSUS menangkap jika inputnya terbukti bukan angka murni
            JOptionPane.showMessageDialog(view, "Input Ketinggian harus berupa angka murni!");

        } catch (Exception ex) {
            // Menangkap eror sistem tersembunyi lainnya dan menampilkan pesan aslinya
            ex.printStackTrace(); // Mencetak detail eror di konsol bawah NetBeans
            JOptionPane.showMessageDialog(view, "Eror Sistem Terjadi: " + ex.toString());
        }
    }

    private void prosesInputAI() {
        // 1. Ambil teks input dan ubah ke huruf kecil semua agar pencarian akurat
        String teks = view.txtAinput.getText().toLowerCase().trim();

        if (teks.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(view, "Tempel teks laporan warga terlebih dahulu!");
            return;
        }

        // 2. Set ID Laporan Otomatis (Ini yang sudah berhasil di tempat Anda)
        view.txtId.setText("LPR-" + (daftarLaporan.size() + 1));

        // 3. LOGIKA EKSTRAKSI LOKASI (Mendukung "diwilayah", "di wilayah", atau "di")
        String lokasi = "";
        if (teks.contains("di wilayah ")) {
            lokasi = teks.split("di wilayah ")[1].split(" ")[0];
        } else if (teks.contains("diwilayah ")) {
            lokasi = teks.split("diwilayah ")[1].split(" ")[0]; // Mengatasi teks tanpa spasi seperti di gambar
        } else if (teks.contains("di ")) {
            lokasi = teks.split("di ")[1].split(" ")[0];
        }

        // Rapikan huruf kapital di awal kata lokasi (misal: jakarta -> Jakarta)
        if (!lokasi.isEmpty()) {
            lokasi = lokasi.substring(0, 1).toUpperCase() + lokasi.substring(1);
        }
        view.txtLokasi.setText(lokasi);

        // 4. LOGIKA EKSTRAKSI KETINGGIAN (Mengambil angka murni sebelum kata 'cm')
        String ketinggian = "";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile("(\\d+)\\s*cm");
        java.util.regex.Matcher m = p.matcher(teks);
        if (m.find()) {
            ketinggian = m.group(1); // Mengambil angka '15' dari '15cm'
        } else {
            // Cadangan jika user hanya mengetik angka setelah kata 'ketinggian'
            if (teks.contains("ketinggian ")) {
                ketinggian = teks.split("ketinggian ")[1].split(" ")[0];
            }
        }
        view.txtKetinggian.setText(ketinggian);

        // 5. SET TANGGAL OTOMATIS (Default Hari Ini)
        java.text.SimpleDateFormat penataTanggal = new java.text.SimpleDateFormat("dd-MM-yyyy");
        String tanggalHariIni = penataTanggal.format(new java.util.Date());
        view.txtTanggal.setText(tanggalHariIni);
    }

    private void updateTabelUI() {
        // PERBAIKAN UTAMA: Ambil model langsung dari JTable visual NetBeans, jangan lewat view.tableModel
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) view.tabelData.getModel();

        // Sekarang ini aman dan tidak akan NullPointerException lagi
        model.setRowCount(0); 

        for (LaporanBencana lb : daftarLaporan) {
            // Memanggil method Polimorfisme
            Object[] row = {
                lb.getIdLaporan(), 
                lb.getLokasi(), 
                ((LaporanBanjir) lb).getKetinggianAir() + " cm", 
                lb.tentukanTingkatBahaya()
            };
            // Masukkan data ke model yang aktif
            model.addRow(row); 
        }
    }

    private void bersihkanForm() {
        view.txtLokasi.setText("");
        view.txtKetinggian.setText("");
        view.txtAinput.setText("");

        // Set ID Laporan selanjutnya secara otomatis
        view.txtId.setText("LPR-" + (daftarLaporan.size() + 1));

        // Set Tanggal hari ini secara otomatis setiap kali form dibersihkan
        java.text.SimpleDateFormat penataTanggal = new java.text.SimpleDateFormat("dd-MM-yyyy");
        view.txtTanggal.setText(penataTanggal.format(new java.util.Date()));
    }

    // Main Method untuk menjalankan aplikasi di NetBeans
    public static void main(String[] args) {
        SipanjirMobileView viewApp = new SipanjirMobileView();
        LlmApiService aiApp = new LlmApiService();
        new SipanjirController(viewApp, aiApp);
        
        viewApp.setVisible(true);
    }
}