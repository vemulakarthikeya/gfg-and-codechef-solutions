import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        // Use a while loop to read all inputs until the end of the file
        while (scanner.hasNextInt()) {
            int num = scanner.nextInt();

            if (num > 0)
                System.out.println("Positive");
            else if (num < 0)
                System.out.println("Negative");
            else
                System.out.println("Zero");
        }
        
        scanner.close();
    }
}