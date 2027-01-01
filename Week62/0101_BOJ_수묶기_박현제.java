import java.io.*;
import java.util.*;
class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        List<Integer> neg = new ArrayList<>();
        List<Integer> pos = new ArrayList<>();
        
        for(int i = 0; i < n; i++){
            int curr = Integer.parseInt(br.readLine());
            if(curr > 0){
                pos.add(curr);
            }else{
                neg.add(curr);
            }
        }
        Collections.sort(pos, Collections.reverseOrder());
        Collections.sort(neg);

        int ans = 0;
        for(int i = 0; i < pos.size() - 1; i += 2){
            int a = pos.get(i);
            int b = pos.get(i + 1);
            if(a == 1 || b == 1){
                ans += a + b;
            }else{
                ans += a * b;
            }

        }
        if(pos.size() % 2 !=0){
            ans += pos.get(pos.size() - 1);
        }

        for(int i = 0; i < neg.size() - 1; i += 2){
            int a = neg.get(i);
            int b = neg.get(i + 1);
            ans += a * b;
        }
        if(neg.size() % 2 !=0){
            ans += neg.get(neg.size() - 1);
        }

        System.out.println(ans);
    }
}
