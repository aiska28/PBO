public class akademikDemo04 {
   public static void main(String[] args) {

      mataKuliah04 mk1 = new mataKuliah04("IF101", "Pemrograman Dasar", 3);
      mataKuliah04 mk2 = new mataKuliah04("IF102", "Struktur Data", 3);
      mataKuliah04 mk3 = new mataKuliah04("IF103", "Basis Data", 3);
      mataKuliah04 mk4 = new mataKuliah04("IF104", "Jaringan Komputer", 2);

      krs04 krs1 = new krs04(5);
      krs1.tambahMataKuliah(mk1);
      krs1.tambahMataKuliah(mk2);
      krs1.tambahMataKuliah(mk3);

      krs04 krs2 = new krs04(3);
      krs2.tambahMataKuliah(mk2);
      krs2.tambahMataKuliah(mk3);
      krs2.tambahMataKuliah(mk4);

      mahasiswa04 mhs1 = new mahasiswa04("244107060034", "Park Chanyeol");
      mhs1.tambahKRS(krs1);

      mahasiswa04 mhs2 = new mahasiswa04("244107060035", "Aiska Amalia");
      mhs2.tambahKRS(krs2);

      System.out.println(mhs1.getInfo());
      System.out.println("-------------------");
      System.out.println(mhs2.getInfo());
      
   }
}