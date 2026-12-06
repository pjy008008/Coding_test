import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());
        // init union find arr
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // position
        List<double[]> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            double x = Double.parseDouble(st.nextToken());
            double y = Double.parseDouble(st.nextToken());
            arr.add(new double[]{x, y});
        }

        // Edges
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        for (int i = 0; i < n-1; i++) {
            for (int j = i + 1; j < n; j++) {
                double sx = arr.get(i)[0];
                double sy = arr.get(i)[1];
                double ex = arr.get(j)[0];
                double ey = arr.get(j)[1];
                double dist = getDist(sx, sy, ex, ey);
                pq.offer(new Edge(i, j, dist));
            }
        }

        int cnt = 0;
        double res = 0;
        while (!pq.isEmpty()) {
            Edge edge = pq.poll();
            int s = edge.s;
            int e = edge.e;
            if (find(s) != find(e)) {
                union(s, e);
                cnt++;
                res += edge.w;
            }
            if (cnt == n - 1) {
                break;
            }
        }
        System.out.println(res);
    }

    private static int find(int a) {
        if (parent[a] == a) {
            return parent[a];
        }
        return parent[a] = find(parent[a]);
    }

    private static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }

    private static double getDist(double sx, double sy, double ex, double ey) {
        return Math.sqrt(Math.pow(ex - sx, 2) + Math.pow(ey - sy, 2));
    }

    static class Edge implements Comparable<Edge> {
        int s;
        int e;
        double w;

        Edge(int s, int e, double w) {
            this.s=s;
            this.e=e;
            this.w=w;
        }
        @Override
        public int compareTo(Edge o) {
            return Double.compare(this.w, o.w);
        }
    }
}