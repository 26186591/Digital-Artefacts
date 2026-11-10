import java.util.Random;
import  java.util.Scanner;
public class challenge {
    public static void main(String[] args)
    {
        Scanner askuser = new Scanner(System.in); // create a scanner object
        System.out.println("enter how much money you would like to bet:");

        Integer moneybetted = askuser.nextInt(); // thsi wil read the input the user gave
        System.out.println("The money betted is: £" + moneybetted);

        Random createrandom = new Random();
        int randomgen = createrandom.nextInt(12) + 1;
        int randomgenn = createrandom.nextInt(12) + 1;
        int randomgennn = createrandom.nextInt(12) + 1;
        // to make this more complicated i might add a dictionary


        if (randomgen >= 1 && randomgen <= 6)
       
            System.out.println("fruit 1 = apple");
       
        if (randomgenn >= 1 && randomgenn <= 6)
       
            System.out.println("fruit 2 = apple");
        if (randomgennn >= 1 && randomgennn <= 6)
       
            System.out.println("fruit 3 = apple");
       
       


         if (randomgen >= 7 && randomgen <= 9)
       
            System.out.println("fruit 1 = orange");
       
        if (randomgenn >= 7 && randomgenn <= 9)
       
            System.out.println("fruit 2 = orange");
        if (randomgennn >= 7 && randomgennn <= 9)
       
            System.out.println("fruit 3 = orange");
       

        if (randomgen >= 10 && randomgen <= 11)
       
            System.out.println("fruit 1 = banana");
       
        if (randomgenn >= 10 && randomgenn <= 11)
       
            System.out.println("fruit 2 = banana");
        if (randomgennn >= 10 && randomgennn <= 11)
       
            System.out.println("fruit 3 = banana");

       
        if (randomgen == 12)
            System.out.println("fruit 1 = watermelon");

        if (randomgenn == 12)
            System.out.println("fruit 2 = watermelon");

        if (randomgennn == 12)
            System.out.println("fruit 3 = watermelon");  // it thinks tis is  boolean

        if (randomgen >= 1 && randomgen <= 6 && randomgenn >= 1 && randomgenn <= 6 && randomgennn >= 1 && randomgennn <= 6)
            System.out.println("Congratulations, you got 3 apples. You win £" + moneybetted * 10);
    

        else if (randomgen >= 7 && randomgen <= 9 && randomgenn >= 7 && randomgenn <= 9 && randomgennn >= 7 && randomgennn <= 9)
            System.out.println("Congratulations, you got 3 oranges. You win £" + moneybetted * 20);
         
        
        else if (randomgen >= 10 && randomgen <= 11 && randomgenn >= 10 && randomgenn <= 11 && randomgennn >= 10 && randomgennn <= 11)
            System.out.println("Congratulations, you got 3 bananas. You win £" + moneybetted * 40);

        else if (randomgen == 12 && randomgenn == 12 && randomgennn == 12)
            System.out.println("Congratulations, you got 3 watermelons. You win £" + moneybetted * 100);
        else
            System.out.println("you have lost");


            
       

       


       }

    }
    

