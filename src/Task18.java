public class Task18 {
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 6};
        int[] array2 = {1, 8, 3, 9, 5, 0};
        int matches = 0;

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] == array2[i]) {
                matches++;
            }
        }

        System.out.println("Matches: " + matches);
    }
}
