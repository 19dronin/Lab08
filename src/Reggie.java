import java.util.Scanner;
public class Reggie
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        String ssn = SafeInput.getRegExString(input,
                "Enter SSN (###-##-####)",
        "^\\d{3}-\\d{2}-\\d{4}$");

        String student = SafeInput.getRegExString(input, "Enter M Number","^(M|m)\\d{8}$");
        String menu = SafeInput.getRegExString(input,"Enter the Menu Options(O,S,V,Q","^[OoSsVvQq]$");

        System.out.println("Your SSN is: " + ssn);
        System.out.println("Your Student M Number is " + student);
        System.out.println("You chose " + menu);


    }
}
