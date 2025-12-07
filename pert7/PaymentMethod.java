public interface PaymentMethod {

    // - processPayment(): digunakan untuk memproses pembayaran
    boolean processPayment(double amount);

    // - getPaymentDetails(): mengembalikan informasi pembayaran
    String getPaymentDetails();

    // - getTransactionFee(): mengembalikan biaya transaksi
    double getTransactionFee();

    // - getBalance(): mengembalikan saldo
    double getBalance();
}
