import java.util.Random;
import java.util.Scanner;

public class Digitalartefacts{
    
    public static void main(String[] args)
    {
    int option = 0;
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
        System.out.println("Welcome to the programme " + firstname + " " + surname + " Congratulations for working at "
        + "for " + work + " for " + yearsatwork + " years");
        System.out.println("Now, let's begin");


       do
       { System.out.println("In this programme you have 4 choices:");
        System.out.println("See your full name");
        System.out.println("Remember where you work");
        System.out.println("Check how many years you have left till you retire");
        System.out.println("Hear some words of encoragement");
        System.out.println("please select (1-4)");
        option = askuser.nextInt();
         

        
        System.out.println("You have not selected an option between 1 - 4");
        System.out.println("please select (1-4)");
        option = askuser.nextInt();

        if (option == 1)
        {
            System.out.println(firstname + " " + surname);
        }
        else if (option == 2 )
        {
            System.out.println("you work at: " + work);
        }
        else if (option == 3)
        {
            
            System.out.println("How old are you?");
            
            int retire = askuser.nextInt();
            retire = 65 - retire;
            System.out.println("you will retire in " + retire + " years");
        }
        else if (option == 4)
        {
            System.out.println("You are doing very well");
        }
        else 
        {
            System.out.println("You have not selected an option between 1 - 4");
        }
    
     
        

        System.out.println("would you like to procced(yes/no)");
        String proceed = askuser.next();
        if (proceed.equals("yes"))
        {

        }
        else if (proceed.equals("no"))
        {
            System.out.println("Goodbye!");
        }
    }
        while (option >= 4 || option <= 1); 
       
}
    }
}

    


        
        
       
    
        
      
    
        
        

    


