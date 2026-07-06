import java.util.Scanner;

public class Tapshiriq_8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("a tərəfini daxil edin: ");
        int a = sc.nextInt();

        System.out.print("b tərəfini daxil edin: ");
        int b = sc.nextInt();

        System.out.print("c tərəfini daxil edin: ");
        int c = sc.nextInt();

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Belə üçbucaq mövcud deyil");
        }
        else if (a == b && b == c) {
            System.out.println("Bərabərtərəfli");
        }
        else if (a == b || a == c || b == c) {
            System.out.println("Bərabəryanlı");
        }
        else {
            System.out.println("Müxtəliftərəfli");
        }

        sc.close();
    }
}