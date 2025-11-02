import java.util.Scanner;
public class SafeInput {
    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;

    }

    public static double getDouble(Scanner input, String prompt) {

        String retString = ""; // Set this to zero length. Loop runs until it isn't

        System.out.print("\n" + prompt + ": "); // show prompt add space
        double val = input.nextDouble();
        input.nextLine();

        return val;

    }

    public static int getInt(Scanner input, String prompt) {
        String retString = "";

        System.out.print("\n" + prompt + ": ");

        int value = input.nextInt();
        input.nextLine();

        return value;
    }


    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int val;

        do
        {
            System.out.println(prompt + " [" + low + "-" + high + "]: ");
            val = pipe.nextInt();
            if(val < low || val > high)
            {
                System.out.println("Out of range. Try again.");
            }
        } while(val < low || val > high);
        return val;


    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double val;

        do
        {
            System.out.println(prompt + " [" + low + "-" + high + "]: ");
            val = pipe.nextDouble();
            if(val < low || val > high)
            {
                System.out.println("Out of range. Try again.");
            }
        } while(val < low || val > high);
        return val;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String theResponse;
        boolean valid = false;
        boolean result = false;
        do
        {
            System.out.println("\n" + prompt + "[Y/N] ");
            theResponse = pipe.nextLine();

            if(theResponse.equalsIgnoreCase("Y"))
            {
                result = true;
                valid = true;
            }
            else if(theResponse.equalsIgnoreCase("N")){
                result = false;
                valid = true;

        } else{
                System.out.println("Invalid input. Please enter Y/N");
            }



        } while(!valid);
        return result;

    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input = "";
        boolean valid = false;

        do {
            System.out.print(prompt + ":");
            if (pipe.hasNextLine()) {
                input = pipe.nextLine();

            } else {
                input = "";
            }

            valid = input.matches(regEx);
            if (!valid) {
                System.out.println("Invalid input. Must match: " + regEx);
            }

        } while(!valid);
        return input;
    }

    public static void getPretty(String prompt)
    {

        int WIDTH = 60;

        for(int i =0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        int PromptLength = prompt.length();
        int innerWidth = WIDTH - 6;
        int spaces = innerWidth - prompt.length();
        int leftSpaces = spaces / 2;
        int rightSpaces = spaces - leftSpaces;

        System.out.print("***");
        for(int i = 0; i < leftSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.print(prompt);

        for(int i = 0; i < rightSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.println("***");


        for(int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();


    }

}

