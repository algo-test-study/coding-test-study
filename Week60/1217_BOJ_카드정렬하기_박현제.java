
import java.io.*;
import java.util.*;

class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=0; i<n; i++){
            pq.offer(Integer.parseInt(br.readLine()));
        }
        int a, b;
        int sum = 0;
        while(pq.size() >= 2){
            a = pq.poll();
            b = pq.poll();
            sum += a+b;
            pq.offer(a+b);
        }
        System.out.println(sum);
    }
}
