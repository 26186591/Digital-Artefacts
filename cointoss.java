import java.util.Random;
import java.util.Scanner;

public class cointoss{
    public static void main(String[] args)
    
    {

        System.out.println("Hello and welcome to the programme. Before we start, lets collect some data about you.");
        Scanner askuser = new Scanner(System.in);
        System.out.println("What is your first name?");
        String firstname = askuser.next();
        System.out.println("What is your surname?");
        String surname = askuser.next();
        System.out.println("Where do you work?");
        String work = askuser.next();
        System.out.println("How many years have you worked for Manchester Metropolitan University?");
        String yearsatwork = askuser.next();
        System.out.println("Okay, all information has been gathered.");
        System.out.println("Welcome to the programme" + firstname + " " + surname + "Congratulations for working at "
        + "for " + work + "for " + yearsatwork + " years");
        System.out.println("Now, let's begin");
        
        

    }

}