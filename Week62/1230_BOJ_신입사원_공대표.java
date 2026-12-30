
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int[][] arr = new int[n][2];

            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());

                arr[i][0] = Integer.parseInt(st.nextToken());
                arr[i][1] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arr, (a, b) -> a[0] - b[0]);

            int answer = 0;
            int min = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                int doc = arr[i][0];
                int interview = arr[i][1];

                if (interview < min) {
                    answer++;
                    min = interview;
                }
            }

            sb.append(answer).append('\n');
        }

        System.out.print(sb);
    }
}
