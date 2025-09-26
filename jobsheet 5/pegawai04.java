public class pegawai04 {
    public String nip;
    public String nama;
    public double gaji;

    // public pegawai04() {
    //     System.out.println("Object dari class Pegawai dibuat");
    // }

    public pegawai04(String nip, String nama, double gaji) {
        this.nip = nip;
        this.nama = nama;
        this.gaji = gaji;
    }

    public String getInfo() {
        String info = "";
        info += "NIP    : " + nip + "\n";
        info += "Nama   : " + nama + "\n";
        info += "Gaji   : " + gaji + "\n";

        return info;
    }
}