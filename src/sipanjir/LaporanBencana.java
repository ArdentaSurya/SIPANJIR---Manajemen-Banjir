package sipanjir;

public abstract class LaporanBencana {
    //Encapsulation
    private String idLaporan;
    private String lokasi;
    private String tanggal;
    
    //Constructor
    public LaporanBencana(String idLaporan, String lokasi, String tanggal) {
        this.idLaporan = idLaporan;
        this.lokasi = lokasi;
        this.tanggal = tanggal;
    }
    
    //Abstract Method
    public abstract String tentukanTingkatBahaya();
    
    //Setter & Getter
    public String getIdLaporan() { return idLaporan; }
    public void setIdLaporan(String idLaporan) { this.idLaporan = idLaporan; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
}
