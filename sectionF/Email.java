package sectionF;    
import java.util.Scanner;
public class Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');

        if (at > 0 &&
            at == lastAt &&
            dot > at + 1 &&
            dot < email.length() - 1 &&
            !email.contains(" ")) {

            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }

        sc.close();
    }
}