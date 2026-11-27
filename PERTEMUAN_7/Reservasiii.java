public class Reservasiii {
    private String nama, jam, makananGratis, minumanGratis;
    private int jumlah;
    private Mejaaa meja;
    private double deposit;

    public Reservasiii(String nama, int jumlah, String jam, Mejaaa meja, double deposit,
            String makananGratis, String minumanGratis) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.jam = jam;
        this.meja = meja;
        this.deposit = deposit;
        this.makananGratis = makananGratis;
        this.minumanGratis = minumanGratis;
    }

    // ===== GETTER =====
    public String getNama() { return nama; }
    public String getJam() { return jam; }
    public int getJumlah() { return jumlah; }
    public Mejaaa getMeja() { return meja; }
    public double getDeposit() { return deposit; }
    public String getMakananGratis() { return makananGratis; }
    public String getMinumanGratis() { return minumanGratis; }

    // ===== SETTER =====
    protected void setNama(String nama) { this.nama = nama; }
    protected void setJam(String jam) { this.jam = jam; }
    protected void setJumlah(int jumlah) { this.jumlah = jumlah; }
    protected void setDeposit(double deposit) { this.deposit = deposit; }

    public void tampilkanInfo() {
        System.out.println(nama + " | " + jumlah + " orang | jam " + jam + " | meja " + meja.getNomorMeja()
            + " | deposit " + deposit + " | bonus: " + makananGratis + " + " + minumanGratis);
    }

    public void batalkan(int jamSekarang, int jamReservasi) {
        if (jamReservasi - jamSekarang < 1) {
            System.out.println("Dibatalkan mendadak, deposit hangus: Rp" + deposit);
        } else {
            System.out.println("Dibatalkan, deposit dikembalikan: Rp" + deposit);
        }
        meja.setTersedia(true);
    }

    // ===== MEMORY MANAGEMENT =====
    // A typical calling sequence + Call Frames - Simple Variables
    public int hitungSelisihJam(int jamSekarang, int jamReservasi) {
        System.out.println("  [frame hitungSelisihJam] parameter: jamSekarang=" + jamSekarang + ", jamReservasi=" + jamReservasi);
        int selisih = jamReservasi - jamSekarang;
        System.out.println("  [frame hitungSelisihJam] variabel lokal: selisih=" + selisih + " -> return, frame dihapus dari stack");
        return selisih;
    }

    // Call Frames - Reference Variables
    public void pindahMeja(Mejaaa mejaBaru) {
        System.out.println("  [frame pindahMeja] field meja lama -> alamat " + System.identityHashCode(this.meja));
        System.out.println("  [frame pindahMeja] parameter mejaBaru -> alamat " + System.identityHashCode(mejaBaru));
        this.meja.setTersedia(true);
        mejaBaru.setTersedia(false);
        this.meja = mejaBaru;
        System.out.println("  [frame pindahMeja] field meja sekarang -> alamat " + System.identityHashCode(this.meja));
    }
}
