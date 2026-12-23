public class LogicalOperator 
{
 public static void main(String[] args) 
{
 int x = 5;
 System.out.println("Logical and: Returns true if both statements are true");
 System.out.println(x > 3 && x < 10);
 System.out.println("Logical or:Returns true if one of the statements is true");
System.out.println(x > 3 || x < 4);
 System.out.println("Logical not:Reverse the result, returns false if the result is true");
 System.out.println(!(x > 3 && x < 10));
 }
}