import java.util.HashSet;
import java.util.Set;

public class ntersectionTwoArrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4};
int[] b = {2, 2, 4, 5};

Set<Integer> set = new HashSet<>();

for (int x : a) set.add(x);

Set<Integer> result = new HashSet<>();

for (int x : b) {
    if (set.contains(x)) result.add(x);
}

System.out.println(result);
    
}
}