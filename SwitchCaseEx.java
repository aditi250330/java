public class SwitchCaseEx 
{
 public static void main(String[] args) 
{
 char cityInitial = 'P';
 switch (cityInitial) 
{
 case 'M':
   System.out.println("Mumbai:financial capital of India.");
 break;
 case 'P':
   System.out.println("Pune:educational institutions, IT industry,pleasant climate.");
 break;
 case 'N':
   System.out.println("Nagpur:oranges, winter capital of Maharashtra.");
 break;
 case 'A':
   System.out.println("Aurangabad:the Ajanta and Ellora caves");
 break;
 case 'K':
   System.out.println("Kolhapur: cultural heritage, temples,Kolhapuri chappals.");
 break;
 default:
  System.out.println("Invalid letter: No information available for this city.");
 }
 }
}