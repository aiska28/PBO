public class rectangle04 {
    public int length;
    public int wide;

    public rectangle04() {
        this.length = 0;
        this.wide = 0;
    }

    public void displayInfo() {
        System.out.println("Length : " + length);
        System.out.println("Wide : " + wide);
    }

    public int getArea() {
        return length * wide;
    }

    public int getCircumference() {
        return 2 * (length + wide);
    }
}