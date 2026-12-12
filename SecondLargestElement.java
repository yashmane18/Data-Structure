public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 15};

int first = Integer.MIN_VALUE;
int second = Integer.MIN_VALUE;

for (int x : arr) {
    if (x > first) {
        second = first;
        first = x;
    } else if (x > second && x != first) {
        second = x;
    }
}

System.out.println(second == Integer.MIN_VALUE
        ? "No second largest" : second);
    }
    
    
}
