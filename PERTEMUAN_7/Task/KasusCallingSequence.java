public class KasusCallingSequence {
    static void fungsiB() {
        System.out.println("-> Sedang berada di dalam fungsiB()");
    }
    static void fungsiA() {
        System.out.println("-> Masuk ke dalam fungsiA()");
        fungsiB();
        System.out.println("-> Keluar dari fungsiA()");
    }
    public static void main(String[] args) {
        System.out.println("1. Program utama (main) dimulai.");
        fungsiA();
        System.out.println("2. Program utama (main) selesai.");
    }
}
