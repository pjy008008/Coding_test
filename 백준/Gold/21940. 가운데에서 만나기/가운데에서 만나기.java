import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        final int INF = 1_000_000_000;

        int[][] dist = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j) {
                    continue;
                }
                dist[i][j] = INF;
            }
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            dist[start][end] = weight;
        }

        for (int mid = 1; mid <= n; mid++) {
            for (int s = 1; s <= n; s++) {
                for (int e = 1; e <= n; e++) {
                    if (dist[s][e] > dist[s][mid] + dist[mid][e]) {
                        dist[s][e] = dist[s][mid] + dist[mid][e];
                    }
                }
            }
        }

        int k = Integer.parseInt(br.readLine());
        Set<Integer> set = new HashSet<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < k; i++) {
            set.add(Integer.parseInt(st.nextToken()));
        }

        int min = Integer.MAX_VALUE;
        List<Integer> res = new ArrayList<>();

        for (int v = 1; v <= n; v++) {
            int localMax = Integer.MIN_VALUE;
            for (int x : set) {
                int sum = dist[x][v] + dist[v][x];
                if (sum > localMax) {
                    localMax = sum;
                }
            }
            if (localMax < min) {
                min = localMax;
                res.clear();
                res.add(v);
            } else if (localMax == min) {
                res.add(v);
            }
        }
        Collections.sort(res);
        StringBuilder sb = new StringBuilder();
        for (int x : res) {
            sb.append(x).append(" ");
        }
        System.out.println(sb);
    }
}