import java.util.*;

public class UserProgram {

    public static void finalMessage(String name, int age, int totalSum) {
        String status;

        if (age >= 13 && age <= 19) {
            status = "teenager";
        } else {
            status = "adult";
        }

        System.out.println("\nHello " + name + "! You are an " + status + ".");
        System.out.println("The sum of your numbers is " + totalSum + ".");
        System.out.println("Thanks for using this program!");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int[] numbers = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        int totalSum = 0;
        for (int num : numbers) {
            totalSum += num;
        }

        finalMessage(name, age, totalSum);

        scanner.close();
    }
}
