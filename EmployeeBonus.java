
import java.util.Scanner;

public class EmployeeBonus {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary;
        int years;
        double bonus = 0;

        System.out.print("Enter salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        years = sc.nextInt();

        if (years > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Bonus amount = " + bonus);

        sc.close();
    }
}
