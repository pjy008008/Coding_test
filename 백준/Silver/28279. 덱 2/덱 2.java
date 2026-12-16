import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Deque;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        Deque<Integer> deque = new LinkedList<>();
        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());
            if (cmd == 1) {
                int x = Integer.parseInt(st.nextToken());
                deque.addFirst(x);
            } else if (cmd == 2) {
                int x = Integer.parseInt(st.nextToken());
                deque.addLast(x);
            } else if (cmd == 3) {
                if (deque.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(deque.removeFirst());
                }
                sb.append("\n");
            } else if (cmd == 4) {
                if (deque.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(deque.removeLast());
                }
                sb.append("\n");
            } else if (cmd == 5) {
                sb.append(deque.size());
                sb.append("\n");
            } else if (cmd == 6) {
                if (deque.isEmpty()) {
                    sb.append(1);
                } else {
                    sb.append(0);
                }
                sb.append("\n");
            } else if (cmd == 7) {
                if (deque.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(deque.peekFirst());
                }
                sb.append("\n");
            } else {
                if (deque.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(deque.peekLast());
                }
                sb.append("\n");
            }
        }
        System.out.println(sb);
    }
}