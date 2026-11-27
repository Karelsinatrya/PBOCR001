public class Mejaaa {
    private int nomorMeja;
    private int kapasitas;
    private boolean tersedia;

    public Mejaaa(int var1, int var2) {
        this.nomorMeja = var1;
        this.kapasitas = var2;
        this.tersedia = true;
    }

    public int getNomorMeja() {
        return this.nomorMeja;
    }

    public int getKapasitas() {
        return this.kapasitas;
    }

    public boolean isTersedia() {
        return this.tersedia;
    }

    public void setTersedia(boolean var1) {
        this.tersedia = var1;
    }

    protected void setNomorMeja(int var1) {
        this.nomorMeja = var1;
    }

    protected void setKapasitas(int var1) {
        this.kapasitas = var1;
    }

    public int hitungSisaKursi(int var1) {
        System.out.println("  [frame hitungSisaKursi] parameter jumlahOrang=" + var1 + " (salinan nilai)");
        int var2 = this.kapasitas - var1;
        var1 = 0;
        System.out.println("  [frame hitungSisaKursi] sisa=" + var2 + ", jumlahOrang (salinan) diubah jadi " + var1);
        return var2;
    }
}
