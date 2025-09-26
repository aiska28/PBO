public class manager04 extends karyawan04{
    private double tunjangan;
    private String bagian;
    private staff04 st[];

    public void setTunjangan(double tunjangan) {
        this.tunjangan = tunjangan;
    }

    public double getTunjangan() {
        return tunjangan;
    }

    public void setBagian(String bagian) {
        this.bagian = bagian;
    }

    public String getBagian() {
        return bagian;
    }

    public void setStaff(staff04 st[]) {
        this.st = st;
    }

    public void viewStaff() {
        int i;
        System.out.println("-----------------");
        for(i = 0;i < st.length; i++) {
            st[i].lihatInfo();
        }
        System.out.println("-----------------");
    }

    public void lihatInfo() {
        System.out.println("Manager : " + this.getBagian());
        System.out.println("NIP : " + this.getNip());
        System.out.println("Nama : " + this.getNama());
        System.out.println("Golongan : " + this.getGolongan());
        System.out.printf("Tunjangan:%.Of\n", this.getTunjangan());
        System.out.printf("Gaji:%.Of\n", this.getGaji());
        System.out.println("Bagian : " + this.getBagian());
        this.viewStaff();
    }

    public double getGaji() {
        return super.getGaji() + tunjangan;
    }
}
