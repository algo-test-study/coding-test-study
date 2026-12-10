import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    private static final int MAX_POSITION = 200_000;
    private static final int[] WALK_STEPS = {-1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        int start = Integer.parseInt(tokens.nextToken());
        int target = Integer.parseInt(tokens.nextToken());

        int[] time = new int[MAX_POSITION + 1];
        Arrays.fill(time, Integer.MAX_VALUE);
        time[start] = 0;

        boolean[] settled = new boolean[MAX_POSITION + 1];
        Deque<Integer> positions = new ArrayDeque<>();
        positions.addFirst(start);

        while (!positions.isEmpty()) {
            int position = positions.removeFirst();
            if (settled[position]) {
                continue;
            }
            if (position == target) {
                break;
            }
            settled[position] = true;

            int teleport = position * 2;
            if (teleport <= MAX_POSITION && time[position] < time[teleport]) {
                time[teleport] = time[position];
                positions.addFirst(teleport);
            }

            int walkTime = time[position] + 1;
            for (int step : WALK_STEPS) {
                int next = position + step;
                if (next >= 0 && next <= MAX_POSITION && walkTime < time[next]) {
                    time[next] = walkTime;
                    positions.addLast(next);
                }
            }
        }

        System.out.println(time[target]);
    }
}
