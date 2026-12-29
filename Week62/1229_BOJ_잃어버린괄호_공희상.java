import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String expression = reader.readLine().trim();

        StringTokenizer groups = new StringTokenizer(expression, "-");
        int result = sumOf(groups.nextToken());
        while (groups.hasMoreTokens()) {
            result -= sumOf(groups.nextToken());
        }

        System.out.println(result);
    }

    private static int sumOf(String group) {
        int sum = 0;
        StringTokenizer numbers = new StringTokenizer(group, "+");
        while (numbers.hasMoreTokens()) {
            sum += Integer.parseInt(numbers.nextToken());
        }
        return sum;
    }
}
