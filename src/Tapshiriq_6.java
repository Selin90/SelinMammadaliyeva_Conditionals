import java.util.Scanner;

public class Tapshiriq_6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Birinci ədədi daxil edin: ");
        double a = sc.nextDouble();

        System.out.print("İkinci ədədi daxil edin: ");
        double b = sc.nextDouble();

        System.out.print("Əməliyyatı daxil edin (+, -, *, /): ");
        String emel = sc.next();

        switch (emel) {
            case "+":
                System.out.println("Nəticə: " + (a + b));
                break;

            case "-":
                System.out.println("Nəticə: " + (a - b));
                break;

            case "*":
                System.out.println("Nəticə: " + (a * b));
                break;

            case "/":
                if (b == 0) {
                    System.out.println("0-a bölmək olmaz!");
                } else {
                    System.out.println("Nəticə: " + (a / b));
                }
                break;

            default:
                System.out.println("Naməlum əməliyyat işarəsi!");
        }

        sc.close();
    }
}