import java.util.Scanner;

public class dev3 {
    static int calculate(int a, int b) 
    {
        try
        {
            return a / b;
        }
        catch(ArithmeticException e)
        {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        finally {
            System.out.println("Execution completed.");
        }
    }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the first number: ");
      int a = sc.nextInt();
      System.out.print("Enter the second number: ");
      int b = sc.nextInt();
      int result = calculate(a, b);
      System.out.println("Result: " + result);
    }
}
