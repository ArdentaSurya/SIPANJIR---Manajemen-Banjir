package sipanjir;

//Inheritance
public class LaporanBanjir extends LaporanBencana implements IValidasiData {
    private double ketinggianAir;
    
    //Constructor (Super)
    public LaporanBanjir(String idLaporan, String lokasi, String tanggal, double ketinggianAir) {
        super(idLaporan, lokasi, tanggal);
        this.ketinggianAir = ketinggianAir;
    }
    
    //Method Overriding dari abstract class
    @Override
    public String tentukanTingkatBahaya() {
        if (this.ketinggianAir >= 150) {
            return "EVAKUASI";
        } else if (this.ketinggianAir >= 80) {
            return "SIAGA";
        } else {
            return "AMAN";
        }
    }
    
    //Metod Overriding dari Interface
    @Override
    public boolean validasiKelengkapan() {
        return !getLokasi().isEmpty() && !getTanggal().isEmpty() && ketinggianAir > 0;
    }

    // Getter & Setter khusus Subclass
    public double getKetinggianAir() { return ketinggianAir; }
    public void setKetinggianAir(double ketinggianAir) { this.ketinggianAir = ketinggianAir; }
}
