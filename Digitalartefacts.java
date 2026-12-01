import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class Digitalartefacts{ 
    
    static Scanner askuser = new Scanner(System.in); // identifying the scanner here so I do ot need to pass multiple times
    static double total = 0;
    static String more = "yes";
    static ArrayList<String> basket = new ArrayList<>();



    public static boolean checkpass(String enterusername, String enterpassword,  String username, String password){
        return enterusername.equals(username) && enterpassword.equals(password);
    }
    public static void receipt(Customer customer)
    {
        System.out.println("-----Customer receipt-----");
        System.out.println("Name: " + customer.getFirstname() + " " + customer.getSurname());
        System.out.println("DOB: " + customer.getDateofBirth());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Username: " + customer.getUsername());
        for (String item : basket) {
            System.out.println(item);
        }
        System.out.println("Your total is: £ " + total);
        // here I will add a receipt function that will print out the total and the items purchased
        System.out.println("Thank you for shopping with us, we hope to see you again soon");
    }


    public static void randomgen()
    {
        System.out.println("We have a random generator game where you can win a certain discount on your asos basket");
        System.out.println("respond with yes if you would like this discount applied");
        String response = askuser.next();
        if (response.equalsIgnoreCase("yes"))
            {
                Random creatorrandom = new Random();
                int random1 = creatorrandom.nextInt(10) + 1;
                int random2 = creatorrandom.nextInt(10) + 1;
                int random3 = creatorrandom.nextInt(10) + 1;

                System.out.println("Your random numbers are: " + random1 + " " + random2 + " "  + random3);

                if (random1 < 6 && random2 < 6 && random3 < 6)
                {
                    System.out.println("you have won a 35% discount on your shopping basket");
                    total = total * 65 / 100;
                }
                else if (random1 < 10 && random2 < 10 && random3 < 10)
                {
                    System.out.println("you have won a 25% discount on your shopping basket");
                    total = total * 75 / 100;
                }
                else 
                {
                    System.out.println("You have not been eligible for a discount");
                }
            }
        else 
            {
                System.out.println("no discount has been applied");
            }
    }
        

    
    public static void mensclothing()
    {
        Product[] items = 
        {
            new Product("T-Shirt", 15),
            new Product("Jeans", 30),
            new Product("Hoodie", 25)
        };
   
    do 
        {
            System.out.println("Here are the items in Mens clothing: "); //going to store items in an array 
            for (int i = 0; i < items.length; i++)
            {
                System.out.println((i + 1) + ", " + items[i].getname() + " - £" + items[i].getprice());
            }

            System.out.println("Please select an option between 1-3");
            Integer clothing = askuser.nextInt(); 

            while (clothing < 1 || clothing > items.length)
            {
                System.out.println("You have selected an invalid option, please select a option between 1-3:"); //added this to prevent out of boundary category to be chosen 
                clothing = askuser.nextInt();
            }
            System.out.println("how many would you like?");
            int quantity = askuser.nextInt();

            while (quantity < 1)
            {
                System.out.println("You have selected an invalid quantity, please select again"); //added this to prevent out of boundary category to be chosen 
                quantity = askuser.nextInt();
            }
                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                System.out.println("you have selected " + items[index].getname());
                total = total + (items[index].getprice() * quantity);
                System.out.println("your total is: £ " +  total);
        
            
            System.out.println("Would you like to select another item? ");
            more = askuser.next();
        }while (more.equalsIgnoreCase("yes"));
           
    }
    

    
    public static void womensclothing()
    {
        Product[] items = 
        {
            new Product("T-Shirt", 15),
            new Product("Jeans", 30),
            new Product("Hoodie", 25)
        };
        do 
            {
                System.out.println("Here are the items in Womens clothing: "); //going to store items in an array 
                for (int i = 0; i < items.length; i++)
                {
                    System.out.println((i + 1) + ", " + items[i].getname() + " - £" + items[i].getprice());
                }

                System.out.println("Please select an option between 1-3");
                Integer clothing = askuser.nextInt(); 
                while (clothing < 1 || clothing > items.length)
                {
                    System.out.println("You have selected an invalid option, please select a option between 1-3:"); //added this to prevent out of boundary category to be chosen 
                    clothing = askuser.nextInt();
                }
                System.out.println("how many would you like?");
                int quantity = askuser.nextInt();
                while (quantity < 1)
                {
                    System.out.println("You have selected an invalid quantity, please select again"); //added this to prevent out of boundary category to be chosen 
                    quantity = askuser.nextInt();
                }
                    int index = clothing - 1;
                    basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                    System.out.println("you have selected " + items[index].getname());
                    total = total + (items[index].getprice() * quantity);
                    System.out.println("your total is: £ " +  total);
            
                System.out.println("Would you like to select another item? ");
                more = askuser.next();
            }while (more.equalsIgnoreCase("yes"));
           
    }
    

    
    public static void kidsclothing()
    {
        Product[] items = 
        {
            new Product("T-Shirt", 15), //items put in an array as well as using OOP 
            new Product("Jeans", 30),
            new Product("Hoodie", 25)
        };
        do 
            {
                System.out.println("Here are the items in Kids clothing: "); 
                for (int i = 0; i < items.length; i++)
                {
                    System.out.println((i + 1) + ", " + items[i].getname() + " - £" + items[i].getprice());
                }

                System.out.println("Please select an option between 1-3");
                Integer clothing = askuser.nextInt(); 

                while (clothing < 1 || clothing > items.length)
                {
                    System.out.println("You have selected an invalid option, please select a option between 1-3:"); //added this to prevent out of boundary category to be chosen 
                    clothing = askuser.nextInt();
                }
                System.out.println("how many would you like?");
                int quantity = askuser.nextInt();
                while (quantity < 1)
                {
                    System.out.println("You have selected an invalid quantity, please select again"); //added this to prevent out of boundary category to be chosen 
                    quantity = askuser.nextInt();
                }
        

                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                    System.out.println("you have selected " + items[index].getname());
                    total = total + (items[index].getprice() * quantity);
                    System.out.println("your total is: £ " +  total);
            
                System.out.println("Would you like to select another item? ");
                more = askuser.next();
            }while (more.equalsIgnoreCase("yes"));
           
    }
    
    
    public static void accessories()
    {
        Product[] items = {
            new Product("Hat", 10),
            new Product("Bracelet", 7),
            new Product("Belt", 5)
        };
        do 
            {
                System.out.println("Here are the items in Accessories: "); //going to store items in an array 
                for (int i = 0; i < items.length; i++)
                {
                    System.out.println((i + 1) + ", " + items[i].getname() + " - £" + items[i].getprice());
                }

                System.out.println("Please select an option between 1-3");
                Integer accessory = askuser.nextInt(); 

                while (accessory < 1 || accessory > items.length)
                {
                    System.out.println("You have selected an invalid option, please select a option between 1-3:"); //added this to prevent out of boundary category to be chosen 
                    accessory = askuser.nextInt();
                }
                System.out.println("how many would you like?");
                int quantity = askuser.nextInt();
                while (quantity < 1)
                {
                    System.out.println("You have selected an invalid quantity, please select again"); //added this to prevent out of boundary category to be chosen 
                    quantity = askuser.nextInt();
                }
        

                
                    int index = accessory - 1;
                    basket.add(items[index].getname() + " - £" + items[index].getprice() + " x " + quantity);
                    System.out.println("you have selected " + items[index].getname());
                    total = total + (items[index].getprice() * quantity);
                    System.out.println("your total is: £ " +  total);
            
                System.out.println("Would you like to select another item? ");
                more = askuser.next();
            }while (more.equalsIgnoreCase("yes"));
           
    }
    


    public static void main(String[] args)
    {
    String enterusername;
    String enterpassword;
    boolean loginsuccessful;
    boolean login = false;
    String proceed = "yes";
    {

        System.out.println("Hello and welcome to ASOS, lets register you with us.");
        System.out.println("What is your first name?");
        String firstname = askuser.next();
        System.out.println("What is your surname?");        String surname = askuser.next();
        System.out.println("What is your DOB?");
        String dob = askuser.next();
        System.out.println("What is your email address?");
        String email = askuser.next();
        System.out.println("Please enter your username: ");
        String username = askuser.next();
        System.out.println("Please enter your password: ");
        String password = askuser.next();

        Customer customer = new Customer(
            firstname, 
            surname, 
            dob, 
            email, 
            username, 
            password
        );

        System.out.println("Okay, all information has been gathered, you have now been registered with us");
        



  
        do
            {
                System.out.println("Please enter your username: ");
                enterusername = askuser.next();
                System.out.println("Please enter your password: ");
                enterpassword = askuser.next();

                // loginsuccessful = enterusername.equals(username) && enterpassword.equals(password);
                loginsuccessful = checkpass(enterusername, enterpassword, customer.getUsername(), customer.getPassword());
            
                if (loginsuccessful)
                {
                    System.out.println("valid username lets get you logged in");
                }
                else 
                {
                    System.out.println("Incorrect username and password, please try again");
                }
            }while (loginsuccessful == false);
                 
    
       do 
        {
            System.out.println("Lets begin with your order, you have 4 categories to choose from");
            System.out.println("Mens Clothing");
            System.out.println("Womens Clothing");
            System.out.println("Kids Clothing");
            System.out.println("Acessories");
            System.out.println("please select an option between 1-4");

            int category = askuser.nextInt();

            while (category < 1 || category > 4)
            {
                System.out.println("You have not selected a category, please select an option between 1 - 4:"); //inputted this to validate that a category is chosen 
                category = askuser.nextInt();
            }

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
        
    
            System.out.println("Would you like to pick a category? Please enter yes or no: ");
            proceed = askuser.next();
        }while(proceed.equalsIgnoreCase("yes"));



    System.out.println("Your shopping basket totals to: £ " + total);
    randomgen();
    receipt(customer);
    }
}
}

        
    
       
       

             
            
       
     
        

    

   


    


        
        
       
    
        
      
    
        
        

    


