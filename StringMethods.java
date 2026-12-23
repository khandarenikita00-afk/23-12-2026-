public class StringMethods {
 public static void main(String[] args){
   String s="Welcome in Java-Programming";
  System.out.println("The length of the string is :"+s.length());
  System.out.println("Character at index 1 is :"+ s.charAt(1));
  System.out.println("Substring from index 7 is :" + s.substring(7));
  System.out.println("Index of 'r' is :" + s.indexOf('r'));
  System.out.println("Lowercase is :" + s.toLowerCase());
  System.out.println("Uppercase is :" + s.toUpperCase());
  System.out.println("Replaced string: " + s.replace("Welcome in Java-Programming","Nikita Khandare"));
}
}