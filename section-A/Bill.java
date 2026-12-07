import java.util.Scanner;
public class Bill{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double subtotal=0;
        for(int i=1;i<=5;i++){
            System.out.println("enter product:" +i+"price:");
            double price=sc.nextDouble();
            System.out.println("enter quantity:");
            int quantity=sc.nextInt();
            subtotal=price*quantity;
        }
        double gst=subtotal*18/100;
        double discount=0;
        if (subtotal>3000) {
            discount=subtotal*5/100;
        }
        double finalBill=subtotal+gst-discount;
        System.out.println("subtotal:"+subtotal);
        System.out.println("gst:"+gst);
        System.out.println("discount:"+discount);
        System.out.println("fina bill:"+finalBill);
    }
}