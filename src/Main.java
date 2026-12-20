import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner scanner  = new Scanner (System.in);

        System.out.print("Enter your name :");
        String name = scanner.nextLine();

        System.out.print("Hello " + name);

        System.out.println("Enter Your Age : ");
        int age = scanner.nextInt();
        System.out.println("The User is " + age +" years old ");

        System.out.println("What is your CGPA ");
        double cgpa = scanner.nextDouble();

        System.out.println("Your CGPA is : " + cgpa );

        scanner.close();



    }
}