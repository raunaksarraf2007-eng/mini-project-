import java.util.Scanner;

public class Studentreport {
    public static void main(String[] args) {

        float m1, m2, m3, m4, m5;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the marks of 5 subjects:");
        m1 = sc.nextFloat();
        m2 = sc.nextFloat();
        m3 = sc.nextFloat();
        m4 = sc.nextFloat();
        m5 = sc.nextFloat();

        float total = m1 + m2 + m3 + m4 + m5;
        float percentage = (total / 500) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 90) {
            System.out.println("Grade: A");
        }
        else if (percentage >= 80) {
            System.out.println("Grade: B");
        }
        else if (percentage >= 70) {
            System.out.println("Grade: C");
        }
        else if (percentage >= 60) {
            System.out.println("Grade: D");
        }
        else {
            System.out.println("Grade: F");
        }

        sc.close();   // good practice to close scanner
    }
}