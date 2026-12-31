import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
        int rows = Integer.parseInt(tokenizer.nextToken());
        int columns = Integer.parseInt(tokenizer.nextToken());

        char[][] source = new char[rows][];
        for (int row = 0; row < rows; row++) {
            source[row] = reader.readLine().trim().toCharArray();
        }
        char[][] target = new char[rows][];
        for (int row = 0; row < rows; row++) {
            target[row] = reader.readLine().trim().toCharArray();
        }

        int count = 0;
        for (int row = 0; row + 2 < rows; row++) {
            for (int column = 0; column + 2 < columns; column++) {
                if (source[row][column] != target[row][column]) {
                    flip(source, row, column);
                    count++;
                }
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (source[row][column] != target[row][column]) {
                    System.out.println(-1);
                    return;
                }
            }
        }

        System.out.println(count);
    }

    private static void flip(char[][] matrix, int top, int left) {
        for (int row = top; row < top + 3; row++) {
            for (int column = left; column < left + 3; column++) {
                matrix[row][column] ^= 1;
            }
        }
    }
}
