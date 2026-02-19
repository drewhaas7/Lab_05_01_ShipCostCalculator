import java.util.Scanner;
public class Main {

    public static void main(String[] args)
    {
        // Declarations
        double itemPrice;
        double shippingPrice;
        final double SHIPPING_COST = 0.02;
        Scanner in = new Scanner(System.in);


        // Prompt user for data entry
        System.out.println("Please enter the price of your items");

        // Accept an input from the user
        itemPrice = in.nextDouble();

        if (itemPrice >= 100)
        {
            System.out.println("Your total cost is above $100, so free shipping keeps your total cost at " + itemPrice + ".");

        }
        else
        {
            shippingPrice = itemPrice * SHIPPING_COST;
            itemPrice = itemPrice + shippingPrice;
            System.out.println("Your total plus shipping is " + itemPrice + ".");


        }


    }
}