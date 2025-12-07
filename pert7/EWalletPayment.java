public class EWalletPayment implements PaymentMethod {

    // - nama penyedia layanan (contoh: Dana, OVO, Gopay)
    private String providerName;
    // - jumlah saldo
    private double balance;
    // - nominal transaksi
    private double lastTransactionAmount;

    // Fee assumption: maybe 1000 or 0? Let's say 0 for e-wallet or small fee.
    // I'll add a constant or attribute for fee logic if needed, or just return 0.
    private final double TRANSACTION_FEE = 1000.0;

    // Constructor
    public EWalletPayment(String providerName, double initialBalance) {
        this.providerName = providerName;
        this.balance = initialBalance;
    }

    @Override
    public boolean processPayment(double amount) {
        // - Pada method processPayment(), lakukan pengecekan kecukupan saldo
        // Checks amount + fee
        double totalCost = amount + getTransactionFee();

        if (balance >= totalCost) {
            balance -= totalCost;
            lastTransactionAmount = amount;
            System.out.println("Pembayaran sebesar Rp " + amount + " berhasil via " + providerName + ".");
            return true;
        } else {
            System.out.println(
                    "Saldo tidak cukup untuk pembayaran Rp " + amount + " (Total: Rp " + totalCost
                            + " termasuk biaya).");
            return false;
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Layanan: " + providerName + " | Saldo: Rp " + balance + " | Biaya: RP " + getTransactionFee()
                + " | Transaksi Terakhir: " + lastTransactionAmount;
    }

    @Override
    public double getTransactionFee() {
        return TRANSACTION_FEE;
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
