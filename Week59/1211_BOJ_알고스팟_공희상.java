import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    private static final int[] ROW_STEP = {-1, 1, 0, 0};
    private static final int[] COL_STEP = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        int cols = Integer.parseInt(tokens.nextToken());
        int rows = Integer.parseInt(tokens.nextToken());

        char[][] maze = new char[rows][];
        for (int row = 0; row < rows; row++) {
            maze[row] = reader.readLine().toCharArray();
        }

        int roomCount = rows * cols;
        int goal = roomCount - 1;
        int[] brokenWalls = new int[roomCount];
        Arrays.fill(brokenWalls, Integer.MAX_VALUE);
        brokenWalls[0] = 0;

        boolean[] settled = new boolean[roomCount];
        Deque<Integer> rooms = new ArrayDeque<>();
        rooms.addFirst(0);

        while (!rooms.isEmpty()) {
            int room = rooms.removeFirst();
            if (settled[room]) {
                continue;
            }
            if (room == goal) {
                break;
            }
            settled[room] = true;

            int row = room / cols;
            int col = room % cols;
            for (int direction = 0; direction < ROW_STEP.length; direction++) {
                int nextRow = row + ROW_STEP[direction];
                int nextCol = col + COL_STEP[direction];
                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }

                int next = nextRow * cols + nextCol;
                int cost = maze[nextRow][nextCol] - '0';
                int total = brokenWalls[room] + cost;
                if (total >= brokenWalls[next]) {
                    continue;
                }

                brokenWalls[next] = total;
                if (cost == 0) {
                    rooms.addFirst(next);
                } else {
                    rooms.addLast(next);
                }
            }
        }

        System.out.println(brokenWalls[goal]);
    }
}
