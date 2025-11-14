import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] mst) {
        Scanner sc = new Scanner(System.in);

        System.out.println("My Name Is Manthan Singh Tomar");
        System.out.print("Enter Principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + simpleInterest);
    }
}
