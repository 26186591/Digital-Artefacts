import java.util.Scanner;
import java.util.Random;
import java.util.Random;
public class eliza {

    public static void main(String[] args)
        {
            // print out an initial greeting 

        Random random = new Random();
        int randomm = random.nextInt(10) + 1;
System.out.println("Hello, how can I help you today?"); 
// set up a scanner to take input from keyboard 
Scanner scanner = new Scanner(System.in); 
int index = 0;
String context = "";



// get input from the user 
String response = "";

response = scanner.nextLine(); 
// check input for key phrases 
if (response.contains("I am")) 
{ // replace 'my' with 'your' so as output is sensible 
    response = response.replace("my", "your");// calculate the character index to start the response string 
    index = response.indexOf("I am"); 
    context = response.substring(index + 4); // respond using the replacement string 
    System.out.println("How long have you been" + context); 
    response = scanner.nextLine(); 

System.out.println("tell me more about it");
response = scanner.nextLine(); 

System.out.println("Is there any specific reason that you want to " + context);
response = scanner.nextLine(); 

System.out.println("are you often " + context);
 
}
else if (response.contains("I want to"))
{
response = response.replace( "my",  "your");
index = response.indexOf("I am");
context = response.substring(index + 7);
System.out.println("why do you want" + context);

response = scanner.nextLine(); 

System.out.println("tell me more about it");
response = scanner.nextLine(); 

System.out.println("Is there any specific reason that you want to " + context);
response = scanner.nextLine(); 

System.out.println("do you often " + context);

}

// otherwise print out a default response 
else if (randomm > 5)
{
System.out.println("Tell me more about that");
}
// else 
else 
System.out.println("how does that make you feel?");
response = scanner.nextLine(); 

System.out.println("tell me more about it");
response = scanner.nextLine(); 

System.out.println("Is there any specific reason that you are  " + context);
response = scanner.nextLine(); 

System.out.println("are you often " + context);
scanner.close();
        }
}





