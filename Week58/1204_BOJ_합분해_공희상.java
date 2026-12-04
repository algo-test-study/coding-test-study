import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static final int MOD = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(tokens.nextToken());
        int k = Integer.parseInt(tokens.nextToken());

        int[] ways = new int[n + 1];
        ways[0] = 1;

        for (int count = 1; count <= k; count++) {
            for (int sum = 1; sum <= n; sum++) {
                ways[sum] = (ways[sum] + ways[sum - 1]) % MOD;
            }
        }

        System.out.println(ways[n]);
    }
}
