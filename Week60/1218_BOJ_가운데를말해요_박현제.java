import java.io.*;
import java.util.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> lh = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> rh = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            int curr = Integer.parseInt(br.readLine());

            if (lh.size() == rh.size()) {
                lh.offer(curr);
            } else {
                rh.offer(curr);
            }

            if (!rh.isEmpty() && lh.peek() > rh.peek()) {
                int minV = rh.poll();
                int maxV = lh.poll();

                lh.offer(minV);
                rh.offer(maxV);
            }

            sb.append(lh.peek()).append('\n');
        }

        System.out.print(sb);
    }
}
