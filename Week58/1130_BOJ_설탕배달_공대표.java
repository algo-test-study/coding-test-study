import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int answer = -1;

        while (N >= 0) {
            if (N % 5 == 0) {
                answer = N / 5;
                break;
            }

            N -= 3;
        }

        System.out.print(answer);
    }
}
