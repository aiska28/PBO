public class inheritanceDemo04 {
    public static void main(String[] args) {
        dosen04 dosen1 = new dosen04();
        dosen04 dosen2 = new dosen04("34329837", "Yansy Ayuningtyas", 3000000, "1989432439");
        System.out.println(dosen2.getAllInfo());

        dosen1.nama = "Yansy Ayuningtyas";
        dosen1.nip = "34329837";
        dosen1.gaji = 3000000;
        dosen1.nidn = "1989432439";

        System.out.println(dosen1.getAllInfo());
    }
}
