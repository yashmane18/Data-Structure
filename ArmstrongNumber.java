public class ArmstrongNumber {
    public static void main(String[] args) {
        int n = 153;
int temp = n, sum = 0;
int digits = String.valueOf(n).length();

while (temp > 0) {
    int d = temp % 10;
    sum += (int) Math.pow(d, digits);
    temp /= 10;
}

System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
    
}
