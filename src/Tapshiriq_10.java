import java.util.Scanner;

public class Tapshiriq_10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Balans yoxla");
        System.out.println("2 - Pul yatır");
        System.out.println("3 - Pul çıxar");
        System.out.println("4 - Çıxış");

        System.out.print("Seçiminizi daxil edin: ");
        int secim = sc.nextInt();

        switch (secim) {

            case 1:
                System.out.println("Balansınız: 1250 AZN");
                break;

            case 2:
                System.out.println("Pul yatırma bölməsi seçildi");
                break;

            case 3:
                System.out.println("Pul çıxarma bölməsi seçildi");
                break;

            case 4:
                System.out.println("Sistemdən çıxış edildi");
                break;

            default:
                System.out.println("Yanlış seçim");
        }

        sc.close();
    }
}