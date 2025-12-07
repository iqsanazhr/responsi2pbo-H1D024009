import java.util.Arrays;
import java.util.Comparator;

class analisisMesin {
    public static void main(String[] args) {

        // Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] invMesin = new defaultMesin[5];

        // Isi array dengan objek mesinMotor
        /*
         * 1. mesinMotor
         * Nama = "Honda Supra X"
         * HP = 125
         * Tipe = "Bebek"
         */
        invMesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");

        // Isi array dengan objek mesinTraktor
        /*
         * 2. mesinTraktor
         * Nama = "Kubota MX5200"
         * HP = 520
         * Kapasitas Tarik = 5.0
         */
        invMesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);

        // Isi array dengan objek mesinTraktorListrik
        /*
         * 3. mesinTraktorListrik
         * Nama = "EcoTrac Z900",
         * HP = 300
         * kapasitasTarik = 4.2
         * kapasitasBaterai = 70
         */
        invMesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);

        // Isi array dengan objek mesinMotor
        /*
         * 4. mesinMotor
         * Nama = "Yamaha R25"
         * HP = 250
         * Tipe = "Sport"
         */
        invMesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");

        // Isi array dengan objek mesinTraktorListrik
        /*
         * 5. mesinTraktorListrik
         * Nama = "Volta FarmX",
         * HP = 200
         * kapasitasTarik = 3.5
         * kapasitasBaterai = 80
         */
        invMesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        for (defaultMesin m : invMesin) {
            m.tampilInfo();
            // Loop untuk menampilkan kategori dan performa
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.printf("Performa: %.1f%n", m.nilaiPerforma());
            System.out.println(); // Jarak
        }

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof)
        for (defaultMesin m : invMesin) {
            // Removing the printing of name -> sound to match valid Java string
            // concatenation and requirements logic if needed.
            // But actually based on logic:

            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi
        defaultMesin maxMesin = invMesin[0];
        for (int i = 1; i < invMesin.length; i++) {
            if (invMesin[i].nilaiPerforma() > maxMesin.nilaiPerforma()) {
                maxMesin = invMesin[i];
            }
        }
        System.out.printf("%s -> %.1f%n", maxMesin.namaMesin, maxMesin.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi
        defaultMesin[] sorted = invMesin.clone();

        Arrays.sort(sorted, new Comparator<defaultMesin>() {
            @Override
            public int compare(defaultMesin m1, defaultMesin m2) {
                // Descending order
                return Double.compare(m2.nilaiPerforma(), m1.nilaiPerforma());
            }
        });

        for (int i = 0; i < 3; i++) {
            System.out.printf("%d. %s -> %.1f%n", (i + 1), sorted[i].namaMesin, sorted[i].nilaiPerforma());
        }
    }
}
