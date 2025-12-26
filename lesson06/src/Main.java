import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = new Random().ints(10, 1, 101).toArray();
        Arrays.stream(a).forEach(x -> System.out.print(x + " "));
        System.out.println("\nsmallest=" + Arrays.stream(a).min().getAsInt() +
                " largest=" + Arrays.stream(a).max().getAsInt());
    }
}