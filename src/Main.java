import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        String trash = "";

        System.out.println("Please enter your birth month: [1-12] ");

        if (in.hasNextInt())
        {
            birthMonth = in.nextInt();
            if (birthMonth > 0 && birthMonth < 13)
            {
                System.out.println("Your birth month is " + birthMonth);
            }
            else
            {
                System.out.println("You must enter a valid month [1-12]");
            }
        }
        else
        {
           trash = in.nextLine();
            System.out.println("You must enter a valid input, not " + trash);
        }


    }
}