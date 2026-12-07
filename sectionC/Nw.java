package sectionC;    
import java.util.Scanner;
public class Nw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ones = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        System.out.print("Enter a three-digit number: ");
        int num = sc.nextInt();

        if (num < 100 || num > 999) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        int hundred = num / 100;
        int remainder = num % 100;

        System.out.print(ones[hundred] + " Hundred ");

        if (remainder < 10) {
            System.out.println(ones[remainder]);
        } else if (remainder < 20) {
            System.out.println(teens[remainder - 10]);
        } else {
            System.out.print(tens[remainder / 10]);

            if (remainder % 10 != 0) {
                System.out.print(" " + ones[remainder % 10]);
            }
            System.out.println();
        }

        sc.close();
    }
}