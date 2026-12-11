class Reservation {
    String nama, jam, makanan, minuman;
    int jumlah;
    Table meja;
    double deposit;

    Reservation(String nama, int jumlah, String jam, Table meja, double deposit, String makanan, String minuman) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.jam = jam;
        this.meja = meja;
        this.deposit = deposit;
        this.makanan = makanan;
        this.minuman = minuman;
    }

    public String getNama() {
        return nama;
    }

    public String getJam() {
        return jam;
    }

    void tampilkanInfo() {
        System.out.println(nama + " | " + jumlah + " orang | jam " + jam + " | meja " + meja.getNomorMeja() + " | deposit " + deposit + " | bonus: " + makanan + " + " + minuman);
    }

    void batalkan(int jamSekarang, int jamReservasi) {
        if (jamReservasi - jamSekarang < 1) {
            System.out.println("Dibatalkan mendadak, deposit hangus: Rp" + deposit);
        } else {
            System.out.println("Dibatalkan, deposit dikembalikan: Rp" + deposit);
        }
        meja.setTersedia(true);
    }
}