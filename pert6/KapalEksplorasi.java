public class KapalEksplorasi extends KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT KHUSUS
    // ==========================================================

    private int modulScan; // kemampuan scan planet (level 1–5)

    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public KapalEksplorasi(String namaKendaraan, int kapasitasPenumpang, int modulScan) {
        super(namaKendaraan, kapasitasPenumpang);
        this.modulScan = modulScan;
    }

    // ==========================================================
    // IMPLEMENTASI ABSTRACT METHOD
    // ==========================================================

    @Override
    void aktifkanMesin() {
        // Jika energi < 15 → "Energi tidak mencukupi untuk memulai ekspedisi!"
        if (getLevelEnergi() < 15) {
            System.out.println("Energi tidak mencukupi untuk memulai ekspedisi!");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    void jelajah(int jarak) {
        // Konsumsi energi: 2% per 1 km (lebih efisien).
        int requiredEnergy = jarak * 2;

        if (requiredEnergy > getLevelEnergi()) {
            System.out.println("Energi tidak cukup untuk menjelajah sejauh " + jarak + " km.");
        } else {
            setLevelEnergi(getLevelEnergi() - requiredEnergy);
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarak + " km.");
        }
    }

    @Override
    void isiEnergi(int jumlah) {
        int current = getLevelEnergi();
        setLevelEnergi(current + jumlah);
        System.out.println("Energi kapal diisi.");
    }

    // ==========================================================
    // METHOD KHUSUS
    // ==========================================================

    public void scanPlanet(String namaPlanet) {
        // "Melakukan scan pada planet [namaPlanet] dengan modul level [modulScan]."
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + modulScan + ".");
    }
}
