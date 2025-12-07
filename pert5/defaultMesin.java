class defaultMesin {
    // Variabel umum mesin (namaMesin, tenagaHP)
    String namaMesin;
    int tenagaHP;

    // Constructor
    defaultMesin(String nama, int hp) {
        this.namaMesin = nama;
        this.tenagaHP = hp;
    }

    void tampilInfo() {
        // Menampilkan: Mesin [namaMesin] | Tenaga: [tenagaHP] HP
        System.out.println("Mesin " + namaMesin + " | Tenaga: " + tenagaHP + " HP");
    }

    double nilaiPerforma() {
        // Perhitungan standar (default): tenagaHP * 1.0
        return tenagaHP * 1.0;
    }

    String kategoriMesin() {
        // Mengembalikan nilai umum:
        return "Mesin Umum";
    }
}
