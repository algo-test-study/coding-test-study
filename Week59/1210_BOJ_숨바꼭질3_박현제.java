import java.io.*;
import java.util.*;

class Main {
    static int n, k;
    static final int MAX = 100001;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        if (n == k) {
            System.out.println(0);
            return;
        }

        int[] time = new int[MAX];
        boolean[] visited = new boolean[MAX];

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(n);
        visited[n] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();

            if (curr == k) {
                System.out.println(time[curr]);
                return;
            }

            int[] nexts = {curr * 2, curr - 1, curr + 1};

            for (int i = 0; i < nexts.length; i++) {
                int next = nexts[i];

                if (next < 0 || next >= MAX) continue;
                if (visited[next]) continue;

                visited[next] = true;

                if (i == 0) {
                    time[next] = time[curr];
                } else {
                    time[next] = time[curr] + 1;
                }

                q.offer(next);
            }
        }
    }
}
