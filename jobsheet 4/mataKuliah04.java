public class mataKuliah04 {
    private String kodeMK;
    private String namaMK;
    private int sks;

    public mataKuliah04(String kode, String nama, int sks) {
        this.kodeMK = kode;
        this.namaMK = nama;
        this.sks = sks;
    }

    public String getKodeMK() {
        return kodeMK; 
    }

    public void setKodeMK(String kode) {
        this.kodeMK = kode; 
    }

    public String getNamaMK() {
        return namaMK;
    }

    public void setNamaMK(String nama) {
        this.namaMK = nama; 
    }

    public int getSks() {
        return sks; 
    }

    public void setSks(int sks) { 
        this.sks = sks; 
    }

    public String getInfo() {
        return kodeMK + " - " + namaMK + " (" + sks + " SKS)";
    }
}