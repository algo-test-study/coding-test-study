
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] distance = new int[100001];
        Arrays.fill(distance, Integer.MAX_VALUE);

        Deque<Integer> deque = new ArrayDeque<>();

        distance[N] = 0;
        deque.addFirst(N);

        while (!deque.isEmpty()) {
            int current = deque.pollFirst();

            if (current == K) {
                System.out.print(distance[current]);
                return;
            }

            int next = current * 2;

            if (next <= 100000 && distance[next] > distance[current]) {
                distance[next] = distance[current];
                deque.addFirst(next);
            }

            next = current - 1;

            if (next >= 0 && distance[next] > distance[current] + 1) {
                distance[next] = distance[current] + 1;
                deque.addLast(next);
            }

            next = current + 1;

            if (next <= 100000 && distance[next] > distance[current] + 1) {
                distance[next] = distance[current] + 1;
                deque.addLast(next);
            }
        }
    }
}
