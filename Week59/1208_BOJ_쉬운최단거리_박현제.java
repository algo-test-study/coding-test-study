import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int [] dx = {0,0,-1,1};
        int [] dy = {1,-1,0,0};

        Queue<int []> q = new ArrayDeque<>();

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int sx = 0;
        int sy = 0;

        int [][] map = new int [n][m];
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 2){
                    sx = i;
                    sy = j;
                }
            }
        }

        int [][]dist = new int[n][m];
        boolean [][]visit = new boolean[n][m];

        q.offer(new int []{sx, sy});

        map[sx][sy] = 0;
        

        while(!q.isEmpty()) {
            int [] cur = q.poll();
            int cx  = cur[0];
            int cy = cur[1];

            for (int i = 0; i < 4; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx >= n || nx < 0 || ny >= m || ny < 0) continue;

                if (map[nx][ny] != 0 && !visit[nx][ny]) {
                    visit[nx][ny] = true;
                    dist[nx][ny] = dist[cx][cy] +1;
                    q.offer(new int[]{nx, ny});
                }
            }
        }
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(map[i][j] == 0){
                    sb.append("0").append(" ");
                }else if(map[i][j] !=0 && !visit[i][j]){
                    sb.append("-1").append(" ");
                }
                else{
                    sb.append(dist[i][j]).append(" ");
                }
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}
