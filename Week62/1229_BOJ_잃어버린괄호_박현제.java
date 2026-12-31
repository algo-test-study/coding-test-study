
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        Stack<String> s = new Stack<>();


        st = new StringTokenizer(br.readLine(), "+-", true);

        int answer = 0;
        int temp =0;
        boolean flag = false;
      
        while (st.hasMoreTokens()) {
            String cur = st.nextToken();
            if (cur.equals("-")) {
                flag = true;
            } else if (cur.equals("+")) {
                continue;
            } else {
                if (flag) {
                    answer -= Integer.parseInt(cur);
                } else {
                    answer += Integer.parseInt(cur);
                }
            }
        }
        System.out.println(answer);
    }
}
