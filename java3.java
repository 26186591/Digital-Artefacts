import java.util.Scanner;

public class java3
{
public static void main(String[] args)
{

Scanner userinput = new Scanner(System.in);
System.out.println("what is your name?");
String input = userinput.next();
System.out.println( "hello " + input);
System.out.println( input +", Its great to meet you!");
System.out.println("Good day, " + input + "." + " How are you today?");

}
}