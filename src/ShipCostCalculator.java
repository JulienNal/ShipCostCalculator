import java.util.Scanner;

public class ShipCostCalculator
{
    public static void main(String[] args) {

        double itemPrice = 0;
        final double SHIP_RATE = 0.02;
        final Double FREE_SHIP_THRESHOLD = 100.0;
        double shipCost = 0.0;
        double totalCost = 0.0;
        String trash = " ";

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the item price: ");
        if(in.hasNextDouble())
        {
            itemPrice = in.nextDouble();
            in.nextLine();

            if (itemPrice >= FREE_SHIP_THRESHOLD)
            {
                shipCost = 0;
                totalCost = itemPrice;

            }
            else
            {
                shipCost = itemPrice * SHIP_RATE;
                totalCost = itemPrice + shipCost;
            }
            System.out.println("Item price: " + itemPrice);
            System.out.println("Ship cost: " + shipCost);
            System.out.println("Total cost: " + totalCost);

        }
        else
        {
            trash = in.nextLine();
            System.out.println("Invalid item price input: " + trash); //User inputs a invalid result
            System.out.println("Exiting... Run the program again.");
            System.exit(0);
        }

    }
}
