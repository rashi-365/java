import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.printf("Enter the principle amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = scanner.nextDouble() /100;

        System.out.printf("Enter the Number of times compounded per year: ");
        timesCompounded = scanner.nextInt();
        System.out.printf("Enter the number of years: ");
        years= scanner.nextInt();

        amount = principal * Math.pow(1 + rate /timesCompounded,timesCompounded* years );

        System.out.printf("The amount after %d is ₹%.2f", years,   amount);
        scanner.close();
    }


}
