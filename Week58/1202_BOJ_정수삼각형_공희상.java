import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] triangle = new int[n][];

        for (int row = 0; row < n; row++) {
            triangle[row] = new int[row + 1];
            StringTokenizer tokens = new StringTokenizer(br.readLine());
            for (int col = 0; col <= row; col++) {
                triangle[row][col] = Integer.parseInt(tokens.nextToken());
            }
        }

        for (int row = n - 2; row >= 0; row--) {
            for (int col = 0; col <= row; col++) {
                triangle[row][col] += Math.max(triangle[row + 1][col], triangle[row + 1][col + 1]);
            }
        }

        System.out.println(triangle[0][0]);
    }
}
