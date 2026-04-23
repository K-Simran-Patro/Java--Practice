//Write a program to demonstrate string class and method
import java.util.*;
class Sclass14
{
    public static void main(String args[])
    {   
	    Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first string: ");
	    String s1 = sc.nextLine();
	    System.out.println("Enter the second string : ");
	    String s2 = sc.nextLine();
	    System.out.println("After concating two string : "+s1.concat("an"));
	    System.out.println("After replacing two string : "+s1.replace(s1,s2));
	    System.out.println("Showing the substring : "+s1.substring(2,5));
	    System.out.println("Checking string 1 and string 2 : "+s2.equals("are"));
	    System.out.println("Converting to lowercase : "+s2.toLowerCase());
	    System.out.println("Converting to uppercase : "+s2.toUpperCase());
	}
}  
