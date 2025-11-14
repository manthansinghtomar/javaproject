import java.util.Scanner;

public class MyException{
    public static void main(String[] mst) {
        Scanner sc = new Scanner(System.in);

        System.out.println("My Name Is Manthan Singh Tomar");
        try {
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            int result = a / b;  
            System.out.println("Result: " + result);

            int arr[] = {10, 20, 30};
            System.out.print("Enter index: ");
            int index = sc.nextInt();

            System.out.println("Value at index " + index + " is " + arr[index]);
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Wrong index enter");
        } 
        catch (Exception e) {
            System.out.println("Error: Some other exception occurred");
        }
        System.out.println("Program continues normally");
    }
}
