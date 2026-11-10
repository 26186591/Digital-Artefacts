import java.util.Scanner;
public class javastory{

    public static void main(String[] args)
    {
        Scanner askuser = new Scanner(System.in);
        System.out.println("Please enter a  name for the main female character:");
        String name1 = askuser.next();
        System.out.println("Please enter a name for the other female character:");
        String name2 = askuser.next();
        System.out.println("Please enter a  name for the male character:");
        String name3 = askuser.next();
        System.out.println("Please enter a name for the other male character:");
        String name4 = askuser.next();
        
        System.out.println("Please enter a city name where the story takes place:");
        String city = askuser.next();
        System.out.println("Please enter the name of a season:");
        String season = askuser.next();
       System.out.println("Please enter a murder weapon: ");
        String weapon = askuser.next();
        System.out.println("Please enter another murder weapon: ");
        String weapon2 = askuser.next();

        System.out.println(
            "Four friends, all used to have fun, \r\n" + //
            "they all lived in " + city + ", where all the drama takes place, \r\n" + //
            "From friendship to disasters, \r\n" + //
            "Where civil blood makes civil hands unclean. \r\n" + //
            
            "everyday they used to go out and mess about until one day kiran, \r\n" +
            "became the big bad wolf and " + name3 + " then hated her: \r\n" + //
            "I dont want to be friends with you guys, coward! "
            
        + name1 + " and " + name4 + " were so confused and was so fed up of this and " + name2 +" \r\n" + //
            "just coudnt care less,  then one day " + name1 + "  \r\n" + //
            "sees shamshamaya and tells him off he starts laughing and says, \r\n" + //
            "I'll no longer be a s boy and mean to " + name1 + ", " + name2 + " and " + name4 + ". \r\n" +
            "Then ZAKS got back together"
        );
    }

}