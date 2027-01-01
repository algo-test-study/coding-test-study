import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(reader.readLine().trim());

        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        long sum = 0;
        boolean hasZero = false;

        for (int index = 0; index < size; index++) {
            int value = Integer.parseInt(reader.readLine().trim());
            if (value > 1) {
                positives.add(value);
            } else if (value == 1) {
                sum += 1;
            } else if (value == 0) {
                hasZero = true;
            } else {
                negatives.add(value);
            }
        }

        Collections.sort(positives, Collections.reverseOrder());
        Collections.sort(negatives);

        sum += pairedSum(positives);
        int negativeCount = negatives.size();
        if (negativeCount % 2 == 1) {
            int leftover = negatives.remove(negativeCount - 1);
            if (!hasZero) {
                sum += leftover;
            }
        }
        sum += pairedSum(negatives);

        System.out.println(sum);
    }

    private static long pairedSum(List<Integer> values) {
        long total = 0;
        int index = 0;
        for (; index + 1 < values.size(); index += 2) {
            total += (long) values.get(index) * values.get(index + 1);
        }
        if (index < values.size()) {
            total += values.get(index);
        }
        return total;
    }
}
