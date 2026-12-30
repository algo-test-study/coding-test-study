import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int testCount = Integer.parseInt(reader.readLine().trim());
        StringBuilder output = new StringBuilder();

        while (testCount-- > 0) {
            int size = Integer.parseInt(reader.readLine().trim());
            int[] interviewRankByDocument = new int[size + 1];
            for (int index = 0; index < size; index++) {
                StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
                int document = Integer.parseInt(tokenizer.nextToken());
                int interview = Integer.parseInt(tokenizer.nextToken());
                interviewRankByDocument[document] = interview;
            }

            int count = 1;
            int bestInterview = interviewRankByDocument[1];
            for (int document = 2; document <= size; document++) {
                if (interviewRankByDocument[document] < bestInterview) {
                    count++;
                    bestInterview = interviewRankByDocument[document];
                }
            }
            output.append(count).append('\n');
        }

        System.out.print(output);
    }
}
