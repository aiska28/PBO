import java.util.Scanner;

public class calcuAiska04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double number1 = sc.nextDouble();

        System.out.println("Add +");
        System.out.println("Subtract -");
        System.out.println("Multiply /");
        System.out.println("Divide *");
        System.out.print("Select operator : ");
        char operator = sc.next().charAt(0);

        System.out.println("nama:");
        char nama =s

        System.out.print("Enter the second number: ");
        double number2 = sc.nextDouble();

        double result = count(number1, number2, operator);

        System.out.println("Hasil: " + result);
    }

    public static double count(double a, double b, char op) {
        double result = 0;
        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b != 0) {
                    result = a / b;
                } else {
                    System.out.println("Error: Division by zero!");
                }
                break;
            default:
                System.out.println("Operator in valid!");
        }
        return result;
    }
}