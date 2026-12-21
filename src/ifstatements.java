import java.util.Scanner;

public class ifstatements {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int age;

        System.out.println("Please enter your age! : ");
        age = scanner.nextInt();

        if(age >= 18) {
            System.out.println("You are an adlut!");
        } else if (age == 0) {
            System.out.println("You need to get a JOB now!!!!");
        } else if (age < 0) {
            System.out.println("You are non existent!");
        } else{
            System.out.println("You are a baby!");
        }

        scanner.close();
    }
}
