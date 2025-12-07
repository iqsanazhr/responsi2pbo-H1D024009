class mesinMotor extends defaultMesin {
    // Variabel khusus mesin motor (tipeMotor)
    String tipeMotor;

    // Constructor
    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        // Override info mesin motor
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // performa = tenagaHP x 1,2
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    // Method unik
    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}
