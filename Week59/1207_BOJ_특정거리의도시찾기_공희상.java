import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        FastInput input = new FastInput();
        int cityCount = input.nextInt();
        int roadCount = input.nextInt();
        int targetDistance = input.nextInt();
        int start = input.nextInt();

        int[] firstRoad = new int[cityCount + 1];
        int[] destination = new int[roadCount + 1];
        int[] nextRoad = new int[roadCount + 1];

        for (int road = 1; road <= roadCount; road++) {
            int from = input.nextInt();
            destination[road] = input.nextInt();
            nextRoad[road] = firstRoad[from];
            firstRoad[from] = road;
        }

        int[] distance = new int[cityCount + 1];
        Arrays.fill(distance, -1);
        distance[start] = 0;

        int[] queue = new int[cityCount];
        int head = 0;
        int tail = 0;
        queue[tail++] = start;

        while (head < tail) {
            int city = queue[head++];
            if (distance[city] == targetDistance) {
                continue;
            }

            for (int road = firstRoad[city]; road != 0; road = nextRoad[road]) {
                int next = destination[road];
                if (distance[next] == -1) {
                    distance[next] = distance[city] + 1;
                    queue[tail++] = next;
                }
            }
        }

        StringBuilder answer = new StringBuilder();
        for (int city = 1; city <= cityCount; city++) {
            if (distance[city] == targetDistance) {
                answer.append(city).append('\n');
            }
        }

        if (answer.length() == 0) {
            System.out.println(-1);
            return;
        }
        System.out.print(answer);
    }

    private static class FastInput {
        private final byte[] buffer = new byte[1 << 16];
        private int position;
        private int length;

        private int read() throws IOException {
            if (position >= length) {
                length = System.in.read(buffer);
                position = 0;
                if (length < 0) {
                    return -1;
                }
            }
            return buffer[position++];
        }

        private int nextInt() throws IOException {
            int current = read();
            while (current != -1 && current <= ' ') {
                current = read();
            }

            int value = 0;
            while (current >= '0' && current <= '9') {
                value = value * 10 + current - '0';
                current = read();
            }
            return value;
        }
    }
}
