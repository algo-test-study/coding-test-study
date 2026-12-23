import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(arr);

        int[] sums = new int[N * N];
        int index = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                sums[index++] = arr[i] + arr[j];
            }
        }

        Arrays.sort(sums);

        for (int i = N - 1; i >= 0; i--) {
            for (int j = 0; j < N; j++) {
                int target = arr[i] - arr[j];

                if (Arrays.binarySearch(sums, target) >= 0) {
                    System.out.print(arr[i]);
                    return;
                }
            }
        }
    }
}
