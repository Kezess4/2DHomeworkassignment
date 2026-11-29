import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {4, 12, 7, 20, 3, 15, 8};

        System.out.print("Enter a limit: ");
        int limit = scanner.nextInt();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > limit) {
                numbers[i] = limit;
            }
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        scanner.close();
    }
}
