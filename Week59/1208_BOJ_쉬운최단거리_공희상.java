import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static final int[] ROW_STEP = {-1, 1, 0, 0};
    private static final int[] COL_STEP = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        int rows = Integer.parseInt(tokens.nextToken());
        int cols = Integer.parseInt(tokens.nextToken());

        int[][] distance = new int[rows][cols];
        int[] queue = new int[rows * cols];
        int head = 0;
        int tail = 0;

        for (int row = 0; row < rows; row++) {
            tokens = new StringTokenizer(reader.readLine());
            for (int col = 0; col < cols; col++) {
                int cell = Integer.parseInt(tokens.nextToken());
                if (cell == 1) {
                    distance[row][col] = -1;
                } else if (cell == 2) {
                    queue[tail++] = row * cols + col;
                }
            }
        }

        while (head < tail) {
            int position = queue[head++];
            int row = position / cols;
            int col = position % cols;

            for (int direction = 0; direction < ROW_STEP.length; direction++) {
                int nextRow = row + ROW_STEP[direction];
                int nextCol = col + COL_STEP[direction];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }
                if (distance[nextRow][nextCol] != -1) {
                    continue;
                }

                distance[nextRow][nextCol] = distance[row][col] + 1;
                queue[tail++] = nextRow * cols + nextCol;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (col > 0) {
                    result.append(' ');
                }
                result.append(distance[row][col]);
            }
            result.append('\n');
        }
        System.out.print(result);
    }
}
