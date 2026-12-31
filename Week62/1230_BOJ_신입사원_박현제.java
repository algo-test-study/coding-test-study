

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        while(t-->0){

            int n = Integer.parseInt(br.readLine());
            int [][] ranks = new int[n][2];

            for(int i=0; i<n; i++){
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());

                ranks[i][0] = a;
                ranks[i][1] = b;
            }

            Arrays.sort(ranks, (a,b) -> a[0] - b[0]);

            int cnt = 1;
            int idx = 0;
            for(int i=1; i<n; i++){
                int cur = ranks[idx][1];
                int next = ranks[i][1];
                if(cur > next){
                    cnt++;
                    idx = i;
                }
            }

            sb.append(cnt).append("\n");
        }

        System.out.println(sb);
    }
}
