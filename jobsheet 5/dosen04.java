public class dosen04 extends pegawai04{
    public String nidn;
    
    public dosen04() {
        //System.out.println(gaji);
        System.out.println("Object dari class Dosen di buat");
    }

    public dosen04(String nip, String nama, double gaji, String nidn) {
        //System.out.println("Object dari class Dosen dibuat dengan constructor berparameter");
        super(nip, nama, gaji);
        this.nidn = nidn;
    }

    public String getInfo() {
        return "NIDN    : " + this.nidn + "\n";
    }

    public String getAllInfo() {
        String info = super.getInfo();
        info += "NIDN       : " + nidn;

        return info;
    }
}
