import java.time.LocalDate;
import java.util.ArrayList;

public class pasien04 {
    private String noRekamMedis;
    private String nama;
    private ArrayList<konsultan04> riwayatKonsultasi;

    public pasien04(String noRekamMedis, String nama) {
        this.noRekamMedis = noRekamMedis;
        this.nama = nama;
        this.riwayatKonsultasi = new ArrayList<>();
    }

    public String getNoRekamMedis() {
        return noRekamMedis;
    }
    
    public void setNoRekamMedis(String noRekamMedis) {
        this.noRekamMedis = noRekamMedis;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getInfo() {
        String info = "";
        info += "Nama              : " + this.nama + "\n";
        info += "No Rekam Medis    : " + this.noRekamMedis + "\n";

        if (!riwayatKonsultasi.isEmpty()) {
            info += "Riwayat Konsultasi:\n";

            for (konsultan04 konsultasi : riwayatKonsultasi) {
                info += konsultasi.getInfo();
            }
            
        } else {
            info += "Belum ada riwayat konsultasi";
        }
        info += "\n";

        return info;
    }

    public void tambahKonsultasi(LocalDate tanggal, pegawai04 dokter, pegawai04 perawat) {
        konsultan04 konsultasi = new konsultan04();
        konsultasi.setTanggal(tanggal);
        konsultasi.setDokter(dokter);
        konsultasi.setPerawat(perawat);
        riwayatKonsultasi.add(konsultasi);
    }
}
