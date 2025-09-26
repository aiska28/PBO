public class demoSquare04 {
    public static void main(String[] args) {
        rectangle04 rectangle = new rectangle04();

        rectangle.length = 28;
        rectangle.wide = 14;

        rectangle.displayInfo();
        System.out.println("Square Area          : " + rectangle.getArea());
        System.out.println("Square Circumference : " + rectangle.getCircumference());
    }
}