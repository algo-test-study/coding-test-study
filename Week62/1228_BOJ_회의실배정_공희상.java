import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(reader.readLine().trim());
        long[][] meetings = new long[size][2];
        for (int index = 0; index < size; index++) {
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
            meetings[index][0] = Long.parseLong(tokenizer.nextToken());
            meetings[index][1] = Long.parseLong(tokenizer.nextToken());
        }

        Arrays.sort(meetings, (a, b) -> {
            if (a[1] != b[1]) {
                return Long.compare(a[1], b[1]);
            }
            return Long.compare(a[0], b[0]);
        });

        int count = 0;
        long lastEnd = Long.MIN_VALUE;
        for (long[] meeting : meetings) {
            if (meeting[0] >= lastEnd) {
                count++;
                lastEnd = meeting[1];
            }
        }

        System.out.println(count);
    }
}
