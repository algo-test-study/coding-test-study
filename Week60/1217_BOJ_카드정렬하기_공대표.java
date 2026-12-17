
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        PriorityQueue<Long> queue = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            queue.offer(Long.parseLong(br.readLine()));
        }

        long answer = 0;

        while (queue.size() > 1) {
            long first = queue.poll();
            long second = queue.poll();

            long sum = first + second;

            answer += sum;

            queue.offer(sum);
        }

        System.out.print(answer);
    }
}
