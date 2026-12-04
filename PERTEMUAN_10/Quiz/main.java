package PERTEMUAN_10.Quiz;

// Program utama
public class main {
    public static void main(String[] args) {
        Hewan h1 = new Hewan();
        Hewan h2 = new Katak();
        Hewan h3 = new Sapi();
        Hewan h4 = new Harimau();

        h1.bergerak();
        h1.makan();
        h1.bersuara();
        System.out.println();

        h2.bergerak();
        h2.makan();
        h2.bersuara();
        System.out.println();

        h3.bergerak();
        h3.makan();
        h3.bersuara();
        System.out.println();

        h4.bergerak();
        h4.makan();
        h4.bersuara();
    }
}
