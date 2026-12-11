public class PowerNumber {
    public static void main(String[] args) {
        
        int base = 2, power = 5;
long result = 1;

while (power > 0) {
    result *= base;
    power--;
}

System.out.println(result);
    }
    
}
