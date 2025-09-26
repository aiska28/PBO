import java.util.ArrayList;

public class mahasiswa04 {
    private String nim;
    private String nama;
    private ArrayList<krs04> krsList;

    public mahasiswa04(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.krsList = new ArrayList<>();
    }

    public String getNim() { 
        return nim; 
    }

    public void setNim(String nim) {
        this.nim = nim; 
    }

    public String getNama() { 
        return nama; 
    }

    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public void tambahKRS(krs04 krs) {
        krsList.add(krs);
    }

    public String getInfo() {
        String result = "NIM: " + nim + "\n";
        result += "Nama: " + nama + "\n";
        result += "KRS:\n";
        for (krs04 k : krsList) {
            result += k.getInfo();
        }
        return result;
    }

}