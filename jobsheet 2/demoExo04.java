public class demoExo04 {
    public static void main(String[] args) {
        exo04 exo = new exo04("EXO", 12, "SM Entertaiment", "EXO-L");

        exo.showInfo();
        exo.performConcert();
        exo.releaseSong("Lucky");
        exo.deleteMember(3);

        exo.showInfo();
    }
}