import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        PriorityQueue<Long> pq = new PriorityQueue<>();
        int n = Integer.parseInt(br.readLine());

        for(int i = 0;i < n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0;j < n;j++){
                long v = Long.parseLong(st.nextToken());

                if(pq.size() < n){
                    pq.offer(v);
                } else if(pq.peek() < v){
                    pq.poll();
                    pq.offer(v);
                }
            }
        }
        System.out.println(pq.poll());
    }
}
