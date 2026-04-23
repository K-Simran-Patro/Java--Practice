import java.util.*;
public class Precedence1 
{
  public static void main(String[] args) {
    int x = 5;
    int y = 10;
    int z = 15;

    // Demonstrates the default precedence of arithmetic operators
    int result1 = x + y * z; // Equivalent to (5 + (10 * 15))
    System.out.println("Result 1: " + result1); // Outputs: Result 1: 155

    // Demonstrates how to override the default precedence using parentheses
    int result2 = (x + y) * z; // Equivalent to ((5 + 10) * 15)
    System.out.println("Result 2: " + result2); // Outputs: Result 2: 225
  }
}