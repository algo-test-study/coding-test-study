import java.io.*;
import java.util.*;
class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        PriorityQueue<Long> q = new PriorityQueue<>();

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            q.add(Long.parseLong(st.nextToken()));
        }

        while(m-- >0){
            long a = q.poll();
            long b = q.poll();
            long c = a + b;
            
            q.add(c);
            q.add(c);
        }

        long sum = 0;
        while (!q.isEmpty()) {
            sum += q.poll();
        }
        
        System.out.println(sum);

    }
}
