public class CheckPalindromeString {
    public static void main(String[] args) {
        String s = "madam";
int l = 0, r = s.length() - 1;
boolean palindrome = true;

while (l < r) {
    if (s.charAt(l++) != s.charAt(r--)) {
        palindrome = false;
        break;
    }
}
System.out.println(palindrome);
    }
    
}
