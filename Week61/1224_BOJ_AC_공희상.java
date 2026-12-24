import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int testCount = Integer.parseInt(reader.readLine().trim());
        StringBuilder output = new StringBuilder();

        while (testCount-- > 0) {
            String commands = reader.readLine().trim();
            int size = Integer.parseInt(reader.readLine().trim());
            String text = reader.readLine().trim();

            int[] values = new int[size];
            StringTokenizer tokenizer = new StringTokenizer(text, "[],");
            for (int index = 0; index < size; index++) {
                values[index] = Integer.parseInt(tokenizer.nextToken());
            }

            int head = 0;
            int tail = size;
            boolean reversed = false;
            boolean failed = false;

            for (int index = 0; index < commands.length(); index++) {
                if (commands.charAt(index) == 'R') {
                    reversed = !reversed;
                } else if (head == tail) {
                    failed = true;
                    break;
                } else if (reversed) {
                    tail--;
                } else {
                    head++;
                }
            }

            if (failed) {
                output.append("error\n");
                continue;
            }

            output.append('[');
            for (int count = 0; count < tail - head; count++) {
                if (count > 0) {
                    output.append(',');
                }
                output.append(reversed ? values[tail - 1 - count] : values[head + count]);
            }
            output.append("]\n");
        }

        System.out.print(output);
    }
}
