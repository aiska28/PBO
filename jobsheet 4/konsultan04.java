import java.time.LocalDate;

public class konsultan04 {
    private LocalDate tanggal;
    private pegawai04 dokter;
    private pegawai04 perawat;

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public pegawai04 getDokter() {
        return dokter;
    }

    public void setDokter(pegawai04 dokter) {
        this.dokter = dokter;
    }

    public pegawai04 perawat() {
        return perawat;
    }

    public void setPerawat(pegawai04 perawat) {
        this.perawat = perawat;
    }

    public String getInfo() {
        String info = "";
        info += "\tTanggal: " + tanggal;
        info += ", Dokter: " + dokter.getInfo();
        info += ", Perawat: " + perawat.getInfo();
        info += "\n";

        return info;
    }
}