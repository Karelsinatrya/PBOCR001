package Quiz;

public class Mahasiswa{
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUAS, double nilaiUTS) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;

    }

    public String getnim(){
        return nim;
    }

    public String getnama(){
        return nama;
    }

    public double getnilaitugas(){
        return nilaiTugas;
    }

    public double nilaiUTS(){
        return nilaiUTS;

    }

    public double getnilaiUAS(){
        return nilaiUAS;

    }

    public void setnilaiTugas(double nilaiTugas){
        if(nilaiTugas >= 0 & nilaiTugas <= 100){
            this.nilaiTugas = nilaiTugas;
    }else{
        System.out.println("Nilai tidak valid");
    }

    }

    public void setnilaiUTS(double nilaiUTS){
        if(nilaiUTS >= 0 & nilaiUTS <= 100){
            this.nilaiTugas = nilaiTugas;

    }else{
        System.out.println("Nilai tidak valid");
    }
    }

    public void setnilaiUAS(double nilaiUAS){
        if(nilaiUAS >= 0 & nilaiUAS <= 100){
            this.nilaiUAS = nilaiUAS;
    }else{
        System.out.println("Nilai tidak valid");
    }
    }

    public String tentukanStatus(){
        double ratarata = (nilaiTugas + nilaiUTS + nilaiUAS) /3;
        if(ratarata >= 60){
            return "lulus";
    }else{
            return "tidak lulus";
    }
    }
}
