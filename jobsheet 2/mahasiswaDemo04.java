public class mahasiswaDemo04 {
    public static void main(String[] args) {

        mahasiswa04 m1 =  new mahasiswa04();
        m1.nim = "023432";
        m1.nama = "Yansy Ayuningtyas";
        m1.alamat = "Nias, Sumatra Utara";
        m1.kelas = "2A";

        //modif
        mahasiswa04 m2 = new mahasiswa04();
        m2.nim = "12345";
        m2.nama = "Aiska Oca";
        m2.alamat = "Kediri, Jawa Timur";
        m2.kelas = "2G";

        mahasiswa04 m3 = new mahasiswa04();
        m3.nim = "54321";
        m3.nama = "Oca Amalia";
        m3.alamat = "Kediri, Jawa Timur";
        m3.kelas = "2I";

        m1.displayBiodata();
        m2.displayBiodata();
        m3.displayBiodata();
    }
}
