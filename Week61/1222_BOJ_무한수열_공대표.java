import java.io.*;
import java.util.*;

public class Main {
    static long P, Q;
    static HashMap<Long, Long> map = new HashMap<>();

    static long solve(long n) {
        if (n == 0) {
            return 1;
        }

        if (map.containsKey(n)) {
            return map.get(n);
        }

        long result = solve(n / P) + solve(n / Q);

        map.put(n, result);

        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        long N = Long.parseLong(st.nextToken());
        P = Long.parseLong(st.nextToken());
        Q = Long.parseLong(st.nextToken());

        System.out.print(solve(N));
    }
}
