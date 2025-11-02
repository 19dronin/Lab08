import java.util.Scanner;

public class FavNumbers
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int favInt;
        double favDouble;


        favDouble = SafeInput.getDouble(in, ("Enter your favorite Double"));
        favInt = SafeInput.getInt(in, "Enter your favorite Integer");

        System.out.println("Double: " + favDouble);
        System.out.println("Int: " + favInt);

       // System.out.println("\nYour full name is: " + favInt + " " + favDouble);

    }
}
