package sectionE;
import java.util.Scanner;
public class Rank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            names[i] = sc.next();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            rank[i] = 1;

            for (int j = 0; j < n; j++) {
                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        System.out.println("\nStudent Rank List:");

        for (int r = 1; r <= n; r++) {
            for (int i = 0; i < n; i++) {
                if (rank[i] == r) {
                    System.out.println(
                        names[i] + " Marks: " + marks[i] +
                        " Rank: " + rank[i]
                    );
                }
            }
        }

        System.out.println("\nTop Three Students:");

        for (int r = 1; r <= 3 && r <= n; r++) {
            for (int i = 0; i < n; i++) {
                if (rank[i] == r) {
                    System.out.println(names[i] + " - " + marks[i]);
                }
            }
        }

        sc.close();
    }
}