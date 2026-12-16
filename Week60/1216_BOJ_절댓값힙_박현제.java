import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PriorityQueue<Integer> q = new PriorityQueue<> (
            (a, b) -> {
                if (Math.abs(a) != Math.abs(b)) {
                    return Math.abs(a) - Math.abs(b);
                } else{
                    return a > b ? 1 : -1;
                }
            }
        );
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());

        while(n-- != 0){
            int temp = Integer.parseInt(br.readLine());
            if(temp == 0){
                if(q.isEmpty()){
                    sb.append("0").append("\n");
                }
                else{
                    sb.append(q.poll()).append("\n");

                }
            }
            else{
                q.offer(temp);
            }
        }
        System.out.println(sb);
    }
}
