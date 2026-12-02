import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            if (n == 0 && m == 0) {
                break;
            }
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }

            PriorityQueue<Edge> pq = new PriorityQueue<>();
            int totalWeight = 0;
            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int s = Integer.parseInt(st.nextToken());
                int e = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                pq.offer(new Edge(s, e, w));
                totalWeight += w;
            }

            int minWeight = 0;
            int cnt = 0;
            while (!pq.isEmpty()) {
                Edge edge = pq.poll();
                int start = edge.s;
                int end = edge.e;
                int weight = edge.w;
                if (find(start) != find(end)) {
                    union(start, end);
                    minWeight += weight;
                    cnt++;
                }
                if (cnt == n - 1) {
                    break;
                }
            }
            System.out.println(totalWeight - minWeight);
        }

    }

    private static int find(int a) {
        if (parent[a] == a) {
            return a;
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

    static class Edge implements Comparable<Edge> {
        int s;
        int e;
        int w;

        Edge(int s, int e, int w) {
            this.s = s;
            this.e = e;
            this.w = w;
        }

        @Override
        public int compareTo(Edge o) {
            return this.w - o.w;
        }
    }
}