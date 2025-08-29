package java_how;
import java.util.Scanner;
public class ReverseString {
    public static void main(String[] args)
    {
        Scanner myobj = new Scanner(System.in);
        
        System.out.println("Enter your string to reverse: ");
        String word = myobj.nextLine();
        String revword = "";
        int i;
        for (i=0; i<word.length(); i++)
        {
            revword = word.charAt(i) + revword;
        }
        myobj.close();
        System.out.println("Reversed word is: " + revword);
        
    }
}
