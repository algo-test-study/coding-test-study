import java.io.*;
import java.util.*;
public class Main {
    static int n, m;
    static int[][] map;
    static int[][] dist;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        dist = new int[n][m];

        for (int i = 0; i < n; i++) {
            String l = br.readLine();

            for (int j = 0; j < m; j++) {
                map[i][j] = l.charAt(j) - '0';
            }

            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        System.out.println(bfs());
    }

    static int bfs() {
        Deque<int[]> q = new ArrayDeque<>();

        q.offerFirst(new int[]{0, 0});
        dist[0][0] = 0;

        while (!q.isEmpty()) {
            int[] curr = q.pollFirst();

            int x = curr[0];
            int y = curr[1];

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;

                int cost = dist[x][y] + map[nx][ny];

                if (dist[nx][ny] <= cost) continue;

                dist[nx][ny] = cost;

                if (map[nx][ny] == 0) {
                    q.offerFirst(new int[]{nx, ny});
                } else {

                    q.offerLast(new int[]{nx, ny});
                }
            }
        }

        return dist[n - 1][m - 1];
    }
}
