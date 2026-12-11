import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        int[][] dist = new int[n][n];
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], 1_000_000_000);
        }
        for (int i = 0; i < n; i++) {
            dist[i][i]=0;
        }
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            if (dist[s - 1][e - 1] == 1_000_000_000) {
                dist[s-1][e-1] = w;
                next[s - 1][e - 1] = e - 1;
            }else{
                dist[s - 1][e - 1] = Math.min(dist[s - 1][e - 1], w);
                next[s - 1][e - 1] = e - 1;
            }
        }

        for (int mid = 0; mid < n; mid++) {
            for (int start = 0; start < n; start++) {
                for (int end = 0; end < n; end++) {
                    if (dist[start][end] > dist[start][mid] + dist[mid][end]) {
                        dist[start][end] = dist[start][mid] + dist[mid][end];
                        next[start][end] = next[start][mid];
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(dist[i][j] == 1_000_000_000 ? 0 : dist[i][j]).append(" ");
            }
            sb.append("\n");
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || dist[i][j] == 1_000_000_000) {
                    sb.append("0\n");
                    continue;
                }
                List<Integer> path = new ArrayList<>();
                int cur = i;
                path.add(cur);

                while (cur != j) {
                    cur = next[cur][j];
                    path.add(cur);
                }

                sb.append(path.size());
                for (int x : path) {
                    sb.append(" ").append(x + 1);
                }
                sb.append("\n");
            }
        }
        System.out.println(sb);
    }
}