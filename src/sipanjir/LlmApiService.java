package sipanjir;

public class LlmApiService {
    //Simulasi pemanggilan prompt AI
    public String[] ekstrakPesanWarga(String teksMentah) {
        // Logika AI tiruan untuk demo (Mencari kata kunci di dalam teks)
        String lokasiHasilAI = ""; 
        String ketinggianHasilAI = "";    

        if (teksMentah.toLowerCase().contains("")) {
            lokasiHasilAI = "";
        }
        if (teksMentah.toLowerCase().contains("") || teksMentah.toLowerCase().contains("")) {
            ketinggianHasilAI = "";
        }

        // Mengembalikan array data [Lokasi, Ketinggian]
        return new String[]{lokasiHasilAI, ketinggianHasilAI};
    }
}
