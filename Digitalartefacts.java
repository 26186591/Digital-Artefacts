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
        System.out.println("----- Customer receipt ----");
        System.out.println("Name: " + customer.getFirstname() + " " + customer.getSurname());
        System.out.println("DOB: " + customer.getDateofBirth());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Username: " + customer.getUsername());
        for (String item : basket) {
            System.out.println("These are the items you have purchased: ");
            System.out.println(item);
        }
        System.out.println("Your total is: £ " + total);
        // here I will add a receipt function that will print out the total and the items purchased
        System.out.println("Thank you for shopping with us, we hope to see you again soon!");
    }


    public static void randomgen()
    {
        System.out.println("Before checkout, play our random generator game for a chance to win an exclusive discount on your ASOS basket.");
        System.out.println("Please respond with yes to apply this discount to your shopping basket.");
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
                    System.out.println("You have won a 35% discount on your shopping basket1");
                    total = total * 65 / 100;
                }
                else if (random1 < 10 && random2 < 10 && random3 < 10)
                {
                    System.out.println("You have won a 25% discount on your shopping basket!");
                    total = total * 75 / 100;
                }
                else 
                {
                    System.out.println("You have not been eligible for a discount.");
                }
            }
        else 
            {
                System.out.println("No discount has been applied.");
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
            Integer clothing = 0;
            while (true)
            {
                try
                {
                    clothing = askuser.nextInt();
                    if (clothing >= 1 && clothing <= items.length)
                        {
                            break;
                        } 
                        System.out.println("You have selected an invalid option...");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }
            }

            System.out.println("How many would you like?");
            int quantity = 0;
            while (true)
            {
                try
                {
                    quantity = askuser.nextInt();
                    if (quantity > 0)
                    {
                        break;
                    }
                    System.out.println("You have seleceted an invalid quatity, please choose a number of how many you would like");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }

            }
            
                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                System.out.println("You have selected " + items[index].getname());
                total = total + (items[index].getprice() * quantity);
                System.out.println("Your total is: £ " +  total);
        
            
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
                Integer clothing = 0;
            while (true)
            {
                try
                {
                    clothing = askuser.nextInt();
                    if (clothing >= 1 && clothing <= items.length)
                        {
                            break;
                        } 
                        System.out.println("You have selected an invalid option...");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }
            }

            System.out.println("How many would you like?");
            int quantity = 0;
            while (true)
            {
                try
                {
                    quantity = askuser.nextInt();
                    if (quantity > 0)
                    {
                        break;
                    }
                    System.out.println("You have seleceted an invalid quatity, please choose a number of how many you would like");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }

            }
            
                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                System.out.println("You have selected " + items[index].getname());
                total = total + (items[index].getprice() * quantity);
                System.out.println("Your total is: £ " +  total);
        
            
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
                 Integer clothing = 0;
            while (true)
            {
                try
                {
                    clothing = askuser.nextInt();
                    if (clothing >= 1 && clothing <= items.length)
                        {
                            break;
                        } 
                        System.out.println("You have selected an invalid option...");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }
            }

            System.out.println("How many would you like?");
            int quantity = 0;
            while (true)
            {
                try
                {
                    quantity = askuser.nextInt();
                    if (quantity > 0)
                    {
                        break;
                    }
                    System.out.println("You have seleceted an invalid quatity, please choose a number of how many you would like");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }

            }
            
                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                System.out.println("You have selected " + items[index].getname());
                total = total + (items[index].getprice() * quantity);
                System.out.println("Your total is: £ " +  total);
        
            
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
                 Integer clothing = 0;
            while (true)
            {
                try
                {
                    clothing = askuser.nextInt();
                    if (clothing >= 1 && clothing <= items.length)
                        {
                            break;
                        } 
                        System.out.println("You have selected an invalid option...");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }
            }

            System.out.println("How many would you like?");
            int quantity = 0;
            while (true)
            {
                try
                {
                    quantity = askuser.nextInt();
                    if (quantity > 0)
                    {
                        break;
                    }
                    System.out.println("You have seleceted an invalid quatity, please choose a number of how many you would like.");
                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                }

            }
            
                int index = clothing - 1;
                basket.add(items[index].getname() + " x" + quantity + " - £" + (items[index].getprice() * quantity));
                System.out.println("You have selected " + items[index].getname());
                total = total + (items[index].getprice() * quantity);
                System.out.println("Your total is: £ " +  total);
        
            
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
        System.out.println("What is your surname?");        
        String surname = askuser.next();
        System.out.println("What is your DOB? (DD/MM/YYYY)");
        String dob = askuser.next();
        while (!dob.matches("\\d{2}/\\d{2}/\\d{4}"))
        {
            System.out.println("Invalid DOB format. Please use DD/MM/YYYY:");
            dob = askuser.next();
        }
        System.out.println("What is your email address?");
        String email = askuser.next();
        while (!email.contains("@"))
        {
            System.out.println("Invalid email. Please enter an email containing '@':"); // added input validation so email is correct
            email = askuser.next();
        }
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
                    System.out.println("Valid username lets get you logged in");
                }
                else 
                {
                    System.out.println("Incorrect username and password, Please try again");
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

            int category = 0;
            while (true)
            {
                try 
                {
                    category = askuser.nextInt();

                    if (category >= 1 && category <= 4)
                    {
                        break;
                    }
                    System.out.println("You have not selected a category, please select an option between 1 - 4:"); //inputted this to validate that a category is chosen 


                }
                catch (Exception e)
                {
                    System.out.println("Please enter a valid number.");
                    askuser.nextLine();
                
                }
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

        
    
       
       

             
            
       
     
        

    

   


    


        
        
       
    
        
      
    
        
        

    


