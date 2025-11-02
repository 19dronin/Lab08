import java.util.Scanner;
public class Checkout
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        int count = 0;


        do
        {
            double thePrice = SafeInput.getRangedDouble(input,"Please enter the price of your item", 0.50,10.00);
            total+= thePrice;
            count++;

            input.nextLine();
        } while(SafeInput.getYNConfirm(input,"Would you like to enter another item?"));

        System.out.printf("You entered %d item(s). Total: $%.2f%n", count, total);

    }
}
