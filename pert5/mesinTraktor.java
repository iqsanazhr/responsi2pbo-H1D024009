class mesinTraktor extends defaultMesin {
    // Variabel khusus mesin traktor (kapasitasTarik)
    double kapasitasTarik;

    // Constructor
    mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        // Output format specific to Traktor seems to be: Mesin Traktor [nama] | Tarik:
        // [tarik] ton | Tenaga: [hp] HP
        // Based on expected output: Mesin Traktor Kubota MX5200 | Tarik: 5.0 ton |
        // Tenaga: 520 HP
        System.out.println(
                "Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // performa = (tenagaHP x 0.9) + (kapasitasTarik x 10)
        return (tenagaHP * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }

    // Method unik
    void suaraMesin() {
        System.out.println("GGGRRRR! Hidup mesinnn!");
    }
}
