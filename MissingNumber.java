public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
int n = arr.length;

int xor = n;

for (int i = 0; i < n; i++) {
    xor ^= i ^ arr[i];
}

System.out.println(xor);
    }
    
}
