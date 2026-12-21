import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(reader.readLine().trim());
        int[] values = new int[size];
        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
        for (int index = 0; index < size; index++) {
            values[index] = Integer.parseInt(tokenizer.nextToken());
        }
        Arrays.sort(values);

        int left = 0;
        int right = size - 1;
        int bestLeft = values[left];
        int bestRight = values[right];
        long bestDistance = Long.MAX_VALUE;

        while (left < right) {
            long sum = (long) values[left] + values[right];
            long distance = Math.abs(sum);
            if (distance < bestDistance) {
                bestDistance = distance;
                bestLeft = values[left];
                bestRight = values[right];
            }
            if (sum == 0) {
                break;
            }
            if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(bestLeft + " " + bestRight);
    }
}
