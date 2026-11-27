class Table {
    private final int nomorMeja, kapasitas;
    private boolean tersedia;

    Table(int nomorMeja, int kapasitas) {
        this.nomorMeja = nomorMeja;
        this.kapasitas = kapasitas;
        this.tersedia = true;
    }

    int getNomorMeja() { 
        return nomorMeja; 
    }
    int getKapasitas() {
        return kapasitas; 
    }
    boolean isTersedia() {
         return tersedia; 
        }

    public void setTersedia(boolean tersedia) { 
        this.tersedia = tersedia;
     }
}
