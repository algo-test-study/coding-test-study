import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s = br.readLine();
        Stack<Integer> stack = new Stack<>();

        String[] arr = s.split("-");

        for (int i = 0; i < arr.length; i++) {
            String[] nums = arr[i].split("\\+");

            int sum = 0;

            for (int j = 0; j < nums.length; j++) {
                sum += Integer.parseInt(nums[j]);
            }

            stack.push(sum);
        }

        int answer = 0;

        while (!stack.isEmpty()) {
            if (stack.size() == 1) {
                answer += stack.pop();
            } else {
                answer -= stack.pop();
            }
        }

        System.out.print(answer);
    }
}
