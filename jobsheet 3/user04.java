public class user04 {
    public String userName;
    public String nama;
    public String email;
    public String alamat;
    public String pekerjaan;

    public user04(String userName, String nama, String email) {
        this.userName = userName;
        this.nama = nama;
        this.email = email;
    }

    public void cetakInfo() {
        System.out.println("User Name : " + userName);
        System.out.println("Nama      : " + nama);
        System.out.println("Email     : " + email);
        System.out.println("Alamat    : " + alamat);
        System.out.println("pekerjaan : " + pekerjaan);
        System.out.println("========================");
    }
}