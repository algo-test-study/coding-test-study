import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine().trim());

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> {
            long absA = Math.abs((long) a);
            long absB = Math.abs((long) b);
            if (absA != absB) {
                return Long.compare(absA, absB);
            }
            return Integer.compare(a, b);
        });

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < count; i++) {
            int value = Integer.parseInt(reader.readLine().trim());
            if (value == 0) {
                if (heap.isEmpty()) {
                    output.append(0).append('\n');
                } else {
                    output.append(heap.poll()).append('\n');
                }
            } else {
                heap.offer(value);
            }
        }

        System.out.print(output);
    }
}
