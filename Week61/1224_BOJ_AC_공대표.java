
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            String p = br.readLine();
            int N = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine(), "[],");

            Deque<Integer> deque = new ArrayDeque<>();

            for (int i = 0; i < N; i++) {
                deque.add(Integer.parseInt(st.nextToken()));
            }

            boolean isReversed = false;
            boolean isError = false;

            for (int i = 0; i < p.length(); i++) {
                char command = p.charAt(i);

                if (command == 'R') {
                    isReversed = !isReversed;
                } else {
                    if (deque.isEmpty()) {
                        isError = true;
                        break;
                    }

                    if (isReversed) {
                        deque.pollLast();
                    } else {
                        deque.pollFirst();
                    }
                }
            }

            if (isError) {
                sb.append("error\n");
                continue;
            }

            sb.append("[");

            while (!deque.isEmpty()) {
                if (isReversed) {
                    sb.append(deque.pollLast());
                } else {
                    sb.append(deque.pollFirst());
                }

                if (!deque.isEmpty()) {
                    sb.append(",");
                }
            }

            sb.append("]\n");
        }

        System.out.print(sb);
    }
}
