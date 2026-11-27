package Quiz;

public class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahun){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahun;

    }

    public void tampilkanInfo(){
        System.out.println("=== Data Buku ===");
        System.out.println("judul       : " + judul);
        System.out.println("penulis     : " + penulis);
        System.out.println("tahun Terbit: " + tahunTerbit);

    }

    public static void main(String[] args){
        Buku buku1 = new Buku("Pemrograman Objek","Karel", 2028);
        Buku buku2 = new Buku("Algoritma Pemrograman","Anjas", 2029);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

    }

}
