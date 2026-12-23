public class StringMethods
{
 public static void main(String[] args) 
{
 String str = "Aditi Gadhire";
System.out.println("Length: " + str.length());
System.out.println("Character at index 1: " + str.charAt(1));
System.out.println("Substring from index 7: " + str.substring(10));
System.out.println("Substring from index 7 to 12: " + str.substring(10, 18));
System.out.println("Index of 'o': " + str.indexOf('o'));
System.out.println("Last index of 'o': " + str.lastIndexOf('M'));
System.out.println("Lowercase: " + str.toLowerCase());
System.out.println("Uppercase: " + str.toUpperCase());
 System.out.println("Concatenated string: " + str.concat(" SY CO Students "));
 System.out.println("Replaced string: " + str.replace('o', 'a'));
 String s1 = " Hello,World! "; 
String s2="C2 Batch";
 System.out.println("Trimmed string: '" + s2.trim() + "'");
 System.out.println("Starts with 'Hello': " + s1.startsWith("Hello"));
 System.out.println("Ends with 'World!': " + s2.endsWith("World!"));
 System.out.println("Contains 'World': " + s1.contains("World"));
 System.out.println("Equals 'Hello, World!': " + s1.equals("Hello, World!"));
 System.out.println("Compare to 'Hello, Java!': " + s1.compareTo("Hello, Java!"));
 String emptyStr = "";
 System.out.println("Is empty: " + emptyStr.isEmpty());
 int num = 42;
 String numStr = String.valueOf(num);
System.out.println("Value of int: " + numStr);
 }
}
