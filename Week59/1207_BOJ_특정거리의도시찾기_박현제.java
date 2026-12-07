import java.io.*;
import java.util.*;
public class Main {

    static int n, m, k, x;
    static Map<Integer, List<Integer>> g = new HashMap<>();
    static int[] dist;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        x = Integer.parseInt(st.nextToken());

        dist = new int[n + 1];
        Arrays.fill(dist, -1);

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            g.computeIfAbsent(a, key -> new ArrayList<>()).add(b);
        }

        bfs(x);

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            if (dist[i] == k) {
                sb.append(i).append('\n');
            }
        }


        if (sb.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.print(sb);
        }
    }

    
    static void bfs(int start) {
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(start);
        dist[start] = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();

            if (dist[curr] == k) {
                continue;
            }

            if (!g.containsKey(curr)) {
                continue;
            }

            for (int next : g.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    q.offer(next);
                }
            }
        }
    }
}
