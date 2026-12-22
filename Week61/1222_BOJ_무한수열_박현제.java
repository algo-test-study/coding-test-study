import java.io.*;
import java.util.*;

class Main {

    static Map<Long, Long> memo = new HashMap<>();
    static long n, p, q;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
      
        n = Long.parseLong(st.nextToken());
        p = Long.parseLong(st.nextToken());
        q = Long.parseLong(st.nextToken());

        System.out.println(getAns(n));
    }
    private static long getAns(long idx){
        if(idx == 0){
            return 1;
        }

        if(memo.containsKey(idx)){
            return memo.get(idx);
        }

        long ans = getAns(idx/p) + getAns(idx/q);
        memo.put(idx, ans);

        return ans;
    }
}
