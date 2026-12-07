package sectionB;
import java.util.Scanner;
public class Insurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (car/bike/other): ");
        String type = sc.next();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity (cc): ");
        int cc = sc.nextInt();

        double premium;

        switch (type.toLowerCase()) {
            case "car":
                premium = 5000;
                break;
            case "bike":
                premium = 2000;
                break;
            case "other":
                premium = 8000;
                break;
            default:
                System.out.println("Invalid vehicle type");
                sc.close();
                return;
        }

        if (age > 5) {
            premium += premium * 0.20;
        }

        if (cc > 1500) {
            premium += premium * 0.15;
        }

        System.out.println("Insurance Premium: ₹" + premium);

        sc.close();
    }
}
