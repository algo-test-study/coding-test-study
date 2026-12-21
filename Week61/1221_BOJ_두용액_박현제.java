import java.io.*;
import java.util.*;

public class Main {
    static List<Integer> nums = new ArrayList<>();
    static int min = Integer.MAX_VALUE;
    static int result = 0;
    static int a = 0;
    static int b = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            nums.add(Integer.parseInt(st.nextToken()));
        }
        
        Collections.sort(nums);
        
        for(int i = 0; i < nums.size(); i++) {

            int s = i + 1;
            int e = nums.size() - 1;

            int tempA = nums.get(i);
            result = Integer.MAX_VALUE;

            while (s <= e) {
                int mid = (s + e) / 2;
                int tempB = nums.get(mid);
                int sum = tempA + tempB;

                int absSum = Math.abs(tempA + tempB);
                if(absSum < min){
                    min = absSum;
                    a = tempA;
                    b = tempB;
                }

                if (sum > 0) {
                    e = mid-1;
                }else if(sum < 0){
                    s = mid+1;
                }else{
                    break;
                }
            }
        }

        System.out.println(a + " " + b);
    }
}
