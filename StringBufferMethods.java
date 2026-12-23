public class StringBufferMethods 
{
 public static void main(String[] args) 
{
 StringBuffer sb = new StringBuffer("Java Programming");
 sb.append(" World");
 System.out.println("After append: " + sb.toString());
 sb.insert(5, " Java");
 System.out.println("After insert: " + sb.toString());
 sb.replace(5, 10, " Readable");
 System.out.println("After replace: " + sb.toString());
 sb.delete(5, 15);
 System.out.println("After delete: " + sb.toString());
 sb.deleteCharAt(5);
 System.out.println("After deleteCharAt: " + sb.toString());
 sb.reverse();
 System.out.println("After reverse: " + sb.toString());
System.out.println("Capacity: " + sb.capacity());
  }
}