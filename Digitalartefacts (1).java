import java.util.Random;
import java.util.Scanner;

public class Digitalartefacts{


    public static void register(String firstname, String surname, String dob, String email)
    {

        System.out.println(firstname + " " + surname);
        System.out.println(dob);   
        System.out.println(email);
    }
    public static void mensclothing()
    {
        Double total = 0;
        String more = "yes";

    do 
        {
            System.out.println("Here are the items in Mens clothing: ");
            System.out.println("1. T-Shirt - £15");
            System.out.println("2. Jeans - £30");
            System.out.println("3. Hoodie - £25");

            System.out.println("Please select an option between 1-3");
            String clothing = askuser.next(); 
            System.out.println("how many would you like?");
            int quantity = askuser.next();

            if (clothing == 1)
            {
                System.out.println("you have selected a T-Shirt");
                total = total + (15 * quantity);
                System.out.println("your total is: " +  total);
                

            }
            else if (clothing == 2)
            {
                System.out.println("you have selected a Jeans");
                total = total + (30 * quantity);
                System.out.println("your total is: " +  total);
            }
            
            else if (clothing == 1)
            {
                System.out.println("you have selected a Hoodie");
                total = total + (25 * quantity);
                System.out.println("your total is: " +  total);
            
            }
            else 
            {
                System.out.println("you have not selected a valid item, please select an item");
            }
    while (moreitems.equals("yes"));
    System.out.println("");

    }
    public static void womensclothing()
    {
        System.out.println("Here are the items in Womens clothing: ");
        System.out.println("1. T-Shirt - £15");
        System.out.println("2. Jeans - £30");
        System.out.println("3. Hoodie - £25");
    }
    public static void kidsclothing()
    {
        System.out.println("Here are the items in Kids clothing: ");
        System.out.println("1. T-Shirt - £15");
        System.out.println("2. Jeans - £30");
        System.out.println("3. Hoodie - £25");
    }
    public static void accessories()
    {
        System.out.println("Here are the items in Accessories ");
        System.out.println("1. ");
        System.out.println("2. ");
        System.out.println("3. ");
    }


    public static void main(String[] args)
    {
    boolean login = false;
    String proceed = "yes";
    {

        System.out.println("Hello and welcome to ASOS, lets register you with us.");
        Scanner askuser = new Scanner(System.in); //this defines the scanner input then ill use ask user from now on 
        System.out.println("What is your first name?");
        String firstname = askuser.next();
        System.out.println("What is your surname?");
        String surname = askuser.next();
        System.out.println("What is your DOB?");
        String dob = askuser.next();
        System.out.println("What is your email address?");
        String email = askuser.next();
        System.out.println("Please enter your username: ");
        String username = askuser.next();
        System.out.println("Please enter your password: ");
        String password = askuser.next();
        System.out.println("Okay, all information has been gathered, you have now been registered with us");
        



       String enterusername;
       String enterpassword;
       boolean loginsuccessful;
        do
            {
                System.out.println("Please enter your username: ");
                enterusername = askuser.next();
                System.out.println("Please enter your password: ");
                enterpassword = askuser.next();

                loginsuccessful = enterusername.equals(username) && enterpassword.equals(password);
            
                if (loginsuccessful)
                {
                    System.out.println("valid username lets get you logged in");
                }
                else 
                {
                    System.out.println("Incorrect username and password, please try again");
                }
            }
                 while (loginsuccessful == false);
                 
    
       do 
       {
        System.out.println("Lets begin with your order, you have 4 categories to choose from");
        System.out.println("Mens Clothing");
        System.out.println("Womens Clothing");
        System.out.println("Kids Clothing");
        System.out.println("Acessories");
        System.out.println("please select an option between 1-4");

        int category = askuser.nextInt();

        if (category == 1)
        {
            mensclothing();
        }
        else if (category == 2)
        {
           womensclothing();
        }
        else if (category == 3)
        {
            kidsclothing();
        }
        else if (category == 4)
        {
            accessories();
        }
        else 
        {
            System.out.println("You have not selected a suitable category try again!");
        }
        System.out.println("Would you like to pick a category? Please enter yes or no: ");
        proceed = askuser.next();
        }
    while(proceed.equals("yes"));
    System.out.println("Your shopping trip has now ended.");
}
    }
}

        
    
       
       

             
            
       
     
        

    

   


    


        
        
       
    
        
      
    
        
        

    


