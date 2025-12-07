public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // ==========================================================
        // PEMBUATAN OBJEK
        // ==========================================================

        // Buat objek PesawatTempur dengan:
        // nama: "Astra-Fury", kapasitas: 2, jumlahRudal: 8
        PesawatTempur plane = new PesawatTempur("Astra-Fury", 2, 8);

        // Buat objek KapalEksplorasi dengan:
        // nama: "Voyager X", kapasitas: 10, modulScan: 4
        KapalEksplorasi ship = new KapalEksplorasi("Voyager X", 10, 4);

        // ==========================================================
        // PENGUJIAN PERILAKU
        // ==========================================================

        System.out.println("--- PESAWAT TEMPUR ---");
        // Aktifkan mesin pesawat
        plane.aktifkanMesin();
        // Pesawat menjelajah 10 km
        plane.jelajah(10);
        // Pesawat menjelajah 30 km (cek energi: 100 - (10*3) = 70. 30km needs 90. 70 <
        // 90, fail)
        plane.jelajah(30);
        // Pesawat menembak 3 rudal
        plane.tembakRudal(3);
        // Tampilkan status pesawat
        plane.tampilStatus();

        System.out.println("\n--- KAPAL EKSPLORASI ---");
        // Aktifkan mesin kapal eksplorasi
        ship.aktifkanMesin();
        // Kapal menjelajah 15 km (Each km needs 2%. 15*2 = 30%. 100-30=70.)
        ship.jelajah(15);
        // Kapal melakukan scanPlanet("Kepler-442b")
        ship.scanPlanet("Kepler-442b");
        // Tampilkan status kapal
        ship.tampilStatus();
    }
}
