package PERTEMUAN_10.Quiz;

public class main {
    public static void main(String[] args) {
        Hewan hewan = new Hewan("Hewan");
        Hewan katak = new Katak();
        Hewan sapi = new Sapi();
        Hewan harimau = new Harimau();

        System.out.println("=== Hewan ===");
        hewan.bergerak();
        hewan.makan();
        hewan.bersuara();

        System.out.println();
        System.out.println("=== Katak ===");
        katak.bergerak();
        katak.makan();
        katak.bersuara();

        System.out.println();
        System.out.println("=== Sapi ===");
        sapi.bergerak();
        sapi.makan();
        sapi.bersuara();

        System.out.println();
        System.out.println("=== Harimau ===");
        harimau.bergerak();
        harimau.makan();
        harimau.bersuara();
    }
}