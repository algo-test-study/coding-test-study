import java.io.*;
import java.util.*;
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(br.readLine());
        }
        Set<Integer> sums = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                sums.add(nums[i] + nums[j]);
            }
        }
        Arrays.sort(nums);

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                int target = nums[i] - nums[j];

                if (sums.contains(target)) {
                    System.out.println(nums[i]);
                    return;
                }
            }
        }
    }
}
