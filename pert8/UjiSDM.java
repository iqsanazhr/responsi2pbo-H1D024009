public class UjiSDM {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM MANAJEMEN SDM ===\n");

        // ==========================================================
        // DATA UJI COBA
        // ==========================================================

        // 1. BUAT OBJEK ProgrammerMagang
        // Gunakan constructor dengan data: "Andi", 50000.0, "1234".
        ProgrammerMagang staff = new ProgrammerMagang("Andi", 50000.0, "1234");

        // 2. PENGUJIAN METODE BERURUTAN

        System.out.println("--- Tes Gaji & Cuti ---");
        // Panggil method hitungGaji(160).
        staff.hitungGaji(160);

        // Cetak hasil dari method getStatusCuti().
        System.out.println("Status Cuti: " + staff.getStatusCuti());

        System.out.println("\n--- Tes Akses Sistem ---");
        // Panggil login("9999") (Tes PIN salah).
        staff.login("9999");

        // Panggil login("1234") (Tes PIN benar).
        staff.login("1234");

        // Cetak hasil dari method getRoleAkses().
        System.out.println("Role Akses: " + staff.getRoleAkses());

        System.out.println("\n--- Tes Kontrak ---");
        // Panggil perpanjangKontrak(6).
        staff.perpanjangKontrak(6);

        // Panggil logout().
        staff.logout();
    }
}