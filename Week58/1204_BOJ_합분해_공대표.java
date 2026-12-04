import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] dp = new int[N + 1][K + 1];

        dp[0][0] = 1;

        for (int j = 1; j <= K; j++) {
            for (int i = 0; i <= N; i++) {
                for (int k = 0; k <= i; k++) {
                    dp[i][j] = (dp[i][j] + dp[k][j - 1]) % 1000000000;
                }
            }
        }

        System.out.println(dp[N][K]);
    }
}
