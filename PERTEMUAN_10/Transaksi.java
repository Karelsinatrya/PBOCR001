public class Transaksi {
    private double deposit;

    public Transaksi(double deposit) {
        this.deposit = deposit;
    }

    public double getDeposit() {
        return deposit;
    }

    protected void setDeposit(double deposit) {
        this.deposit = deposit;
    }

    // Method dasar untuk Polymorphism (di-override oleh subclass)
    public void tampilkanInfo() {
        System.out.println("[Transaksi] Nominal deposit: Rp" + deposit);
    }
}
