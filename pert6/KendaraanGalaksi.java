public abstract class KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT/STATE (semua private)
    // ==========================================================

    private String namaKendaraan;
    private int levelEnergi; // 0–100
    private int kapasitasPenumpang;

    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100; // default 100
    }

    // ==========================================================
    // GETTER (Protected or Public to be accessible by subclasses or main)
    // ==========================================================

    // Changing to public/protected as subclasses might need them, or use proper
    // encapsulation.
    // Given the requirement "semua private", we stick to private and use getters.

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public int getLevelEnergi() {
        return levelEnergi;
    }

    // Setter for subclasses to modify energy (since attribute is private)
    protected void setLevelEnergi(int levelEnergi) {
        this.levelEnergi = levelEnergi;
        if (this.levelEnergi > 100)
            this.levelEnergi = 100;
        if (this.levelEnergi < 0)
            this.levelEnergi = 0;
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    // ==========================================================
    // METHOD BIASA
    // ==========================================================

    // Method final tampilStatus()
    public final void tampilStatus() {
        // "[namaKendaraan] | Energi: [levelEnergi]% | Kapasitas: [kapasitasPenumpang]
        // awak"
        // Example output: Astra-Fury | Energi: 70% | Kapasitas: 2 orang
        System.out.println(
                namaKendaraan + " | Energi: " + levelEnergi + "% | Kapasitas: " + kapasitasPenumpang + " orang");
    }

    // ==========================================================
    // ABSTRACT METHOD (WAJIB DIIMPLEMENTASI SUBCLASS)
    // ==========================================================

    abstract void aktifkanMesin();

    abstract void jelajah(int jarak);

    abstract void isiEnergi(int jumlah);
}
