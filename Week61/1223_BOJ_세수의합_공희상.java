import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(reader.readLine().trim());
        long[] values = new long[size];
        for (int index = 0; index < size; index++) {
            values[index] = Long.parseLong(reader.readLine().trim());
        }
        Arrays.sort(values);

        long[] pairSums = new long[size * (size + 1) / 2];
        int count = 0;
        for (int first = 0; first < size; first++) {
            for (int second = first; second < size; second++) {
                pairSums[count++] = values[first] + values[second];
            }
        }
        Arrays.sort(pairSums);

        for (int target = size - 1; target >= 0; target--) {
            for (int third = 0; third <= target; third++) {
                if (Arrays.binarySearch(pairSums, values[target] - values[third]) >= 0) {
                    System.out.println(values[target]);
                    return;
                }
            }
        }
    }
}
