public class PaymentTest {

    public static void main(String[] args) {

        System.out.println("=== TES SISTEM PEMBAYARAN ===");

        // - Buat objek dari EWalletPayment e.g. Gopay with 50000 balance
        EWalletPayment gopay = new EWalletPayment("Gopay", 50000);

        // 1. Menampilkan data sebelum transaksi
        System.out.println("\n[Sebelum Transaksi]");
        System.out.println(gopay.getPaymentDetails());

        // 2. Memproses pembayaran
        // Case 1: Success (10000)
        System.out.println("\n[Proses Transaksi 1: Rp 10.000]");
        gopay.processPayment(10000);

        System.out.println("Saldo saat ini: Rp " + gopay.getBalance());

        // Case 2: Fail (Amount > Balance) (e.g. 50000, balance is now ~39000)
        System.out.println("\n[Proses Transaksi 2: Rp 50.000]");
        gopay.processPayment(50000);

        System.out.println("Saldo saat ini: Rp " + gopay.getBalance());

        // 3. Menampilkan data setelah transaksi
        System.out.println("\n[Setelah Transaksi]");
        System.out.println(gopay.getPaymentDetails());

    }
}
