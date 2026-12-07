import java.util.*;
public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("monthly salary:");
        double monthly=sc.nextDouble();
        System.out.println("working days:");
        int workingdays=sc.nextInt();
        System.out.println("present days:");
        int presentdays=sc.nextInt();
        if (workingdays<=0||presentdays<0||presentdays>workingdays) {
            System.out.println("invalid attendance details...!!!");
        }
        else{
            double perdaysalary=monthly/workingdays;
            double payablesalary=perdaysalary*presentdays;
            System.out.println("monthly salary:"+monthly);
            System.out.println("present days:"+presentdays);
            System.out.println("absent days:"+(workingdays-presentdays));
            System.out.println("payable salary:"+payablesalary);
        }
    }
}
