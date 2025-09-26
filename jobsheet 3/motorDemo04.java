public class motorDemo04 {
    public static void main(String[] args) {
        //experiment 2
        motor04 motor1 = new motor04();
        motor1.displayStatus();

        motor1.setPlatNomor("B 0838");
        motor1.setKecepatan(50);
        motor1.displayStatus();

        motor04 motor2 = new motor04();
        motor2.setPlatNomor("N 9840 AB");
        motor2.setIsMesinOn(true);
        motor2.setKecepatan(40);
        motor2.displayStatus();

        motor04 motor3 = new motor04();
        motor3.setPlatNomor("D 8343 CV");
        motor3.setKecepatan(60);
        motor3.displayStatus();
        
        // motor1.platNomor = "B 0838 XZ";

        // int kecepatanBaru = 50;

        // if (!motor1.isMesinOn && kecepatanBaru > 0) {
        //     System.out.println("Kecepatan tidak boleh lebih dari 0 jika mesin off");
        // } else {
        //     motor1.kecepatan = kecepatanBaru;
        // }

        // motor1.displayStatus();


        // motor04 motor1 = new motor04();
        // motor1.displayStatus();

        // motor1.platMotor = "B 0838 xz";
        // motor1.kecepatan = 50;
        // motor1.displayStatus();

        // motor04 motor2 = new motor04();
        // motor2.platMotor = "N G840 AB";
        // motor2.isMesinOn = true;
        // motor2.kecepatan = 40;
        // motor2.displayStatus();

        // motor04 motor3 = new motor04();
        // motor3.platMotor = "D 8343 CV";
        // motor3.kecepatan = 60;
        // motor3.displayStatus();

        //pengecek an
        // motor04 motor1 = new motor04();
        // motor1.displayStatus();

        // motor1.platMotor = "B 0838 xz";

        // int kecepatanBaru = 50;

        // if (!motor1.isMesinOn && kecepatanBaru > 0) {
        //     System.out.println("Kecepatan tidak boleh lebih dari 0 jika mesin off");
        // } else {
        //     motor1.kecepatan = kecepatanBaru;
        // }
        // motor1.displayStatus();

        // motor04  motor2 = new motor04();
        // motor2.platMotor = "N G840 AB";
        // motor2.isMesinOn = true;
        // kecepatanBaru = 40;

        // if (!motor2.isMesinOn && kecepatanBaru < 0) {
        //     System.out.println("Kecepatan tidak boleh lebih dari 0 jika mesin off");
        // } else {
        //     motor2.kecepatan = kecepatanBaru;
        // }
        // motor2.displayStatus();
       
        // motor04 motor3 = new motor04();
        // motor3.platMotor = "D 8434 CV";
        // kecepatanBaru = 60;

        // if (!motor3.isMesinOn && kecepatanBaru > 0) {
        //     System.out.println("Kecepatan tidak boleh lebih dari 0 jika mesin off");
        // } else {
        //     motor3.kecepatan = kecepatanBaru;
        // }
        // motor3.displayStatus();        



    }
}
