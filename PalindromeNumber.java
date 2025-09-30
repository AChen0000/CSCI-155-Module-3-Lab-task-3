import java.util.Scanner;
public class PalindromeNumber {
public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      while (true) { // add loop 
          // Enter a three-digit integer
          System.out.print("Enter a three-digit integer (or 0 to quit): ");
          int number = input.nextInt();

          // Exit 
          if (number == 0) {
              System.out.println("Goodbye!");
              break;
          }

          // Get the first digit (hundreds place)
          int firstDigit = number / 100;

          // Get the last digit (ones place)
          int lastDigit = number % 10;

          // Check if first and last digits are the same
          if (firstDigit == lastDigit) {
              System.out.println(number + " is a palindrome");
          } else {
              System.out.println(number + " is not a palindrome");
          }
      }

      input.close();
  }
}
