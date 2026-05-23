package kodbud;
import java.util.Scanner;
public class calculator {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    double num1, num2;
    char operation;

    System.out.print("Enter first number: ");
    num1 = sc.nextDouble();

    System.out.print("Enter second number: ");
    num2 = sc.nextDouble();

    System.out.print("Choose operation (+, -, *, /): ");
    operation = sc.next().charAt(0);

    switch(operation) {

        case '+':
            System.out.println("Result = " + (num1 + num2));
            break;

        case '-':
            System.out.println("Result = " + (num1 - num2));
            break;

        case '*':
            System.out.println("Result = " + (num1 * num2));
            break;

        case '/':
            if(num2 != 0) {
                System.out.println("Result = " + (num1 / num2));
            } else {
                System.out.println("Cannot divide by zero");
            }
            break;

        default:
            System.out.println("Invalid operation");
    }

    sc.close();
}
}
