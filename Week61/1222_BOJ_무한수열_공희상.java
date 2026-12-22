import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Map<Long, Long> memo = new HashMap<>();
    private static long p;
    private static long q;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        p = scanner.nextLong();
        q = scanner.nextLong();
        System.out.println(solve(n));
    }

    private static long solve(long index) {
        if (index == 0) {
            return 1;
        }
        Long cached = memo.get(index);
        if (cached != null) {
            return cached;
        }
        long value = solve(index / p) + solve(index / q);
        memo.put(index, value);
        return value;
    }
}
