public class DuplicateNumber {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2};
        int n = arr.length;

        int xor = 0;

        for (int i = 0; i < n; i++) {
            xor ^= arr[i];
        }

        for (int i = 1; i <= n - 1; i++) {
            xor ^= i;
        }

        System.out.println(xor);
    }
}
