import java.nio.channels.Pipe;
import java.util.Scanner;
public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int year;
        int month;
        int hours;
        int minutes;
        int day;

        month = SafeInput.getRangedInt(input, "Enter birth year", 1950, 2015);
        year = SafeInput.getRangedInt(input, "Enter birth month", 1,12);

        int maxDay;
        switch(month)
        {
            case 2:
                maxDay = 29;
                break;
            case 4: case 6: case 9: case 11:
                maxDay = 30;
                break;
            default:
                maxDay = 31;
                break;
        }
        day = SafeInput.getRangedInt(input,"Enter birth day", 1, maxDay);
        hours = SafeInput.getRangedInt(input, "Enter the hour you were born in", 1,24);
        minutes = SafeInput.getRangedInt(input,"Enter the minute you were born in",1,60);


System.out.println("Born in: " + month + "-" + year + "-"+ day);
System.out.print("At " + hours + ":" + minutes);
    }




}
