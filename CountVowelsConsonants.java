public class CountVowelsConsonants {
    public static void main(String[] args) {
        
        String s = "Hello World".toLowerCase();
int vowels = 0, consonants = 0;

for (char c : s.toCharArray()) {
    if (c >= 'a' && c <= 'z') {
        if ("aeiou".indexOf(c) >= 0) vowels++;
        else consonants++;
    }
}
System.out.println(vowels + " " + consonants);
    }
    
}
