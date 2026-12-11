// Subclass kedua dari Class Transaksi (Hierarchical Inheritance).
public class Pembayaran extends Transaksi {
    private static final double DEPOSIT_WAJIB = 250000;

    public Pembayaran(double deposit) {
        super(deposit);
    }

    public boolean depositValid() {
        return getDeposit() == DEPOSIT_WAJIB;
    }
    @Override
    public void tampilkanInfo() {
        String status = depositValid() ? "VALID (Lunas)" : "TIDAK VALID";
        System.out.println("[Pembayaran] Deposit: Rp" + getDeposit()
                + " | Wajib: Rp" + DEPOSIT_WAJIB + " | Status: " + status);
    }
}
