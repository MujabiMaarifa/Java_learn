package java_how;
import java.util.Scanner; //imposrt scanner to handle user input

public class Sum {
    public static void main(String[] args)
    {
        int x, y, sum;
        //create a scanner object
        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        x = myObj.nextInt(); // read user input
        System.out.println("Enter the second number: ");
        y = myObj.nextInt();

        myObj.nextLine();
        // sum = x + y;
        // System.out.println("The sum is: " + sum);
        //ask user to enter the opeartion to perform
        System.out.println("Enter the operator('+'): ");
        char operator = myObj.next().charAt(0);
        
        
        if(operator == '+') {
            sum = x + y;
            System.out.println("The sum is: " + sum);
        } else{
            System.err.println("Invalid operator");
        }
        myObj.close();
    }
}
