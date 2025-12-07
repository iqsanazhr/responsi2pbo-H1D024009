public class PesawatTempur extends KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT KHUSUS
    // ==========================================================

    private int jumlahRudal;

    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public PesawatTempur(String namaKendaraan, int kapasitasPenumpang, int jumlahRudal) {
        super(namaKendaraan, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    // ==========================================================
    // IMPLEMENTASI ABSTRACT METHOD
    // ==========================================================

    @Override
    void aktifkanMesin() {
        // Jika energi < 20 → tampilkan "Energi terlalu rendah! Mesin tidak dapat
        // diaktifkan."
        if (getLevelEnergi() < 20) {
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    void jelajah(int jarak) {
        // Konsumsi energi: 3% per 1 km.
        int requiredEnergy = jarak * 3;

        // Jika energi tidak cukup → tampilkan pesan gagal.
        if (requiredEnergy > getLevelEnergi()) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        } else {
            // Jika cukup → kurangi energi dan tampilkan message.
            setLevelEnergi(getLevelEnergi() - requiredEnergy);
            System.out.println("Pesawat tempur menjelajah sejauh " + jarak + " km.");
        }
    }

    @Override
    void isiEnergi(int jumlah) {
        // Tambah energi sampai max 100%.
        int current = getLevelEnergi();
        setLevelEnergi(current + jumlah);
        System.out.println("Energi berhasil diisi.");
    }

    // ==========================================================
    // METHOD KHUSUS
    // ==========================================================

    public void tembakRudal(int jumlah) {
        // - Jika jumlahRudal cukup → kurangi dan tampilkan
        if (jumlahRudal >= jumlah) {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        } else {
            System.out.println("Gagal menembak, jumlah rudal tidak cukup.");
        }
    }
}
