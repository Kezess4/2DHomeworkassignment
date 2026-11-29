import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[6];
        int passed = 0;

        System.out.println("Enter 6 scores (0-100):");
        for (int i = 0; i < scores.length; i++) {
            scores[i] = scanner.nextInt();
            if (scores[i] >= 60) {
                passed++;
            }
        }

        System.out.println("Passed: " + passed);
        scanner.close();
    }
}
