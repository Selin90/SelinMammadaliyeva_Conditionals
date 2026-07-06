import java.util.Scanner;

public class Tapshiriq_13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Çəkini daxil edin (kq): ");
        double cekı = sc.nextDouble();

        System.out.print("Boyu daxil edin (metr): ");
        double boy = sc.nextDouble();

        double bmi = cekı / (boy * boy);

        System.out.println("BMI: " + bmi);

        if (bmi < 18.5) {
            System.out.println("Arıq");
        }
        else if (bmi <= 24.9) {
            System.out.println("Normal");
        }
        else if (bmi <= 29.9) {
            System.out.println("Artıq çəkili");
        }
        else {
            System.out.println("Piylənmə");
        }

        sc.close();
    }
}