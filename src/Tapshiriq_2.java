import java.util.Scanner;

public class Tapshiriq_2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a ədədini daxil edin: ");
        int a = scanner.nextInt();

        System.out.print("b ədədini daxil edin: ");
        int b = scanner.nextInt();

        System.out.print("c ədədini daxil edin: ");
        int c = scanner.nextInt();

        int max = a;
        int min = a;

        // Ən böyük
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        // Ən kiçik
        if (b < min) {
            min = b;
        }
        if (c < min) {
            min = c;
        }

        System.out.println("Ən böyük: " + max);
        System.out.println("Ən kiçik: " + min);

        scanner.close();
        //həm b, həm c eyni vaxtda yoxlanmalıdır deyə else if istifadə etmədim
    }
}