import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] a = new int[n + 1];
        int[] prev = new int[n + 1];
        int[] next = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
            prev[i] = i == 1 ? n : i - 1;
            next[i] = i == n ? 1 : i + 1;
        }

        StringBuilder sb = new StringBuilder();
        int cur = 1;

        for (int i = 0; i < n; i++) {
            sb.append(cur);
            if (i == n - 1) {
                break;
            }
            sb.append(' ');

            int x = a[cur];
            int l = prev[cur];
            int r = next[cur];

            next[l] = r;
            prev[r] = l;

            if (x > 0) {
                cur = r;
                for (int j = 1; j < x; j++) {
                    cur = next[cur];
                }
            } else {
                cur = l;
                for (int j = 1; j < -x; j++) {
                    cur = prev[cur];
                }
            }
        }

        System.out.println(sb);
    }
}