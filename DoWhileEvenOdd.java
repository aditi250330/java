import java.util.Scanner;
public class DoWhileEvenOdd 
{
 public static void main(String[] args) 
{
 Scanner scanner = new Scanner(System.in);
 int number;
 do 
{
 System.out.print("Enter a number (0 to exit): ");
 number = scanner.nextInt();
 if (number != 0 && number % 2 == 0) 
{
 System.out.println(number + " is an even number.");
} 
else if (number != 0 && number % 2 != 0) 
{
 System.out.println(number + " is an odd number.");
 } 
else 
{
 System.out.println("Exiting the program.");
 }
 } while (number != 0);
 }
}