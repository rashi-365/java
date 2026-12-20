import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        double total;
        char currency = '₹';


        System.out.print("What you wanna buy? : ");
        item = scanner.nextLine();

        //System.out.println(item);

        System.out.println("What's the price of the product");
        price =scanner.nextDouble();

        //System.out.println(price);

        System.out.println("How many of those did you get?");
        quantity = scanner.nextInt();

        //System.out.println(quantity);

        total = price * quantity;
        System.out.println("The amount to be paid is : " +  total + currency );

        scanner.close();
    }
}