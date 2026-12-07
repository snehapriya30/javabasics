package sectionC;    
import java.util.Scanner;
public class Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Enter a positive number");
            sc.close();
            return;
        }

        int binary = 0;
        int place = 1;

        while (num > 0) {
            int remainder = num % 2;

            binary += remainder * place;
            place *= 10;

            num /= 2;
        }

        System.out.println("Binary Equivalent: " + binary);

        sc.close();
    }
}
