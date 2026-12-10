import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();
        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());
            if (cmd == 1) {
                int x = Integer.parseInt(st.nextToken());
                stack.addLast(x);
            } else if (cmd == 2) {
                if(!stack.isEmpty()){
                    sb.append(stack.peekLast()).append("\n");
                    stack.removeLast();
                }else{
                    sb.append(-1).append("\n");
                }
            } else if (cmd == 3) {
                sb.append(stack.size()).append("\n");
            } else if (cmd == 4) {
                if (stack.isEmpty()) {
                    sb.append(1);
                }else{
                    sb.append(0);
                }
                sb.append("\n");
            }else{
                if(!stack.isEmpty()){
                    sb.append(stack.peekLast()).append("\n");
                }else{
                    sb.append(-1).append("\n");
                }
            }
        }
        System.out.println(sb);
    }
}