import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    private static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        parent = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            list.add(new int[]{x, y});
        }

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int sx = list.get(i)[0];
                int sy = list.get(i)[1];
                int ex = list.get(j)[0];
                int ey = list.get(j)[1];

                double dist = Math.sqrt(Math.pow(ex - sx, 2) + Math.pow(ey - sy, 2));
                pq.offer(new Edge(i + 1, j + 1, dist));
            }
        }

        int cnt = 0;
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            if (union(a, b)) {
                cnt++;
            }
        }

        double res = 0;
        while (!pq.isEmpty()) {
            Edge edge = pq.poll();
            if (union(edge.s, edge.e)) {
                cnt++;
                res += edge.w;
            }
            if (cnt == n - 1) {
                break;
            }
        }
        System.out.printf("%.2f",res);
    }

    private static int find(int a) {
        if (parent[a] == a) {
            return parent[a];
        }

        return parent[a] = find(parent[a]);
    }

    private static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootB] = rootA;
            return true;
        }
        return false;
    }

    static class Edge implements Comparable<Edge> {
        int s;
        int e;
        double w;

        Edge(int s, int e, double w) {
            this.s = s;
            this.e = e;
            this.w = w;
        }

        @Override
        public int compareTo(Edge o) {
            return Double.compare(this.w, o.w);
        }
    }
}