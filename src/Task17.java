public class Task17 {
    public static void main(String[] args) {
        int[] original = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            doubled[i] = original[i] * 2;
        }

        System.out.print("Original: ");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.println();

        System.out.print("Doubled: ");
        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
        System.out.println();
    }
}
