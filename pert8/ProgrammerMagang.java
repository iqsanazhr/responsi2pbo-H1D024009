// CLASS ProgrammerMagang harus MENGIMPLEMENTASIKAN (implements) KaryawanKontrak dan AksesSistem
public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    // ==========================================================
    // ATRIBUT/STATE (Dibutuhkan untuk menyimpan data objek)
    // ==========================================================

    // Deklarasikan 4 atribut private:
    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin;

    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    // Buat satu constructor yang menerima 3 parameter (nama, gajiPerJam,
    // pinRahasia).
    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false; // Inisialisasi default 'false'
    }

    // ==========================================================
    // IMPLEMENTASI METHOD DARI KaryawanKontrak
    // ==========================================================

    // @Override: IMPLEMENTASIKAN hitungGaji(int jamKerja)
    @Override
    public double hitungGaji(int jamKerja) {
        // LOGIKA: Hitung gaji (jamKerja * gajiPerJam) dan tampilkan hasilnya.
        double totalGaji = jamKerja * gajiPerJam;
        // Check if logic requires printing inside method or just returning.
        // File says "dan tampilkan hasilnya". But return type is double. I'll do both.
        System.out.println("Gaji " + nama + " (" + jamKerja + " jam) = Rp " + totalGaji);
        return totalGaji;
    }

    // @Override: IMPLEMENTASIKAN perpanjangKontrak(int durasiBulan)
    @Override
    public void perpanjangKontrak(int durasiBulan) {
        // LOGIKA: Tampilkan pesan konfirmasi perpanjangan kontrak.
        System.out.println("Kontrak atas nama " + nama + " diperpanjang selama " + durasiBulan + " bulan.");
    }

    // @Override: IMPLEMENTASIKAN getStatusCuti() (Override Default Method)
    @Override
    public String getStatusCuti() {
        // LOGIKA: Kembalikan nilai String yang spesifik untuk magang: "Tersedia 5
        // hari".
        return "Tersedia 5 hari (Khusus Magang)";
    }

    // ==========================================================
    // IMPLEMENTASI METHOD DARI AksesSistem
    // ==========================================================

    // @Override: IMPLEMENTASIKAN login(String pin)
    @Override
    public void login(String pin) {
        // Cek jika sudah login
        if (sedangLogin) {
            System.out.println("Anda sudah login sebelumnya atas nama " + nama);
            return;
        }

        // LOGIKA: Cek apakah pin yang diterima sama dengan pinRahasia.
        if (pin.equals(pinRahasia)) {
            sedangLogin = true;
            System.out.println("LOGIN SUKSES! Selamat datang, " + nama);
        } else {
            System.out.println("LOGIN GAGAL! PIN salah.");
        }
    }

    // @Override: IMPLEMENTASIKAN logout()
    @Override
    public void logout() {
        // Cek jika belum login
        if (!sedangLogin) {
            System.out.println("GAGAL LOGOUT: Anda belum login.");
            return;
        }

        // LOGIKA: Ubah sedangLogin = false dan tampilkan pesan logout.
        sedangLogin = false;
        System.out.println("LOGOUT BERHASIL. Sampai jumpa.");
    }

    // @Override: IMPLEMENTASIKAN getRoleAkses() (Override Default Method)
    @Override
    public String getRoleAkses() {
        // LOGIKA: Kembalikan nilai String yang spesifik untuk magang: "Magang IT".
        return "Magang IT";
    }
}