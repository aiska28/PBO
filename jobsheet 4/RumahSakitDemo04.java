import java.time.LocalDate;

public class RumahSakitDemo04 {
    public static void main(String[] args) {
        pegawai04 ani = new pegawai04("123", "dr. Ani");
        pegawai04 bagus = new pegawai04("456", "dr. Bagus");

        pegawai04 desi = new pegawai04("1234", "Ns. Desi");
        pegawai04 eka = new pegawai04("4567", "Ns. Eka");

        pasien04 pasien1 = new pasien04("343298", "Puspa Widya");
        pasien1.tambahKonsultasi(LocalDate.of(2011, 9, 11), ani, desi);
        pasien1.tambahKonsultasi(LocalDate.of(2021, 9, 11), bagus, eka);

        System.out.println(pasien1.getInfo());

        pasien04 pasien2 = new pasien04("997744", "Yenny Anggraeni");
        System.out.println(pasien2.getInfo());
    }
}