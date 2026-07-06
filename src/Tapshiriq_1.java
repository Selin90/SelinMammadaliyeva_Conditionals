import java.util.Scanner;
public class Tapshiriq_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tam ədəd daxil edin: ");
        int tamEded = scanner.nextInt();

        if (tamEded %2==0){
            System.out.println("Ədəd cütdür!");
        }else {
            System.out.println("Ədəd təkdir!");
        }

        if (tamEded > 0){
            System.out.println("Ədəd müsbətdir!");
        }else if (tamEded == 0){
            System.out.println("Ədəd 0-a bərabərdir!");
        }else{
            System.out.println("Ədəd mənfidir!");
        }

    }
}