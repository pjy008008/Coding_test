import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Main {
    private static int[] parent;
    private static int[] size;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for (int test = 0; test < t; test++) {
            int f = Integer.parseInt(br.readLine());
            // init
            HashMap<String, Integer> map = new HashMap<>();
            int idx = 1;
            parent = new int[2 * f + 1];
            for (int i = 1; i <= 2 * f; i++) {
                parent[i] = i;
            }
            size = new int[2 * f + 1];
            Arrays.fill(size, 1);

            for (int i = 0; i < f; i++) {
                st = new StringTokenizer(br.readLine());
                String a = st.nextToken();
                String b = st.nextToken();
                if (!map.containsKey(a)) {
                    map.put(a, idx);
                    idx++;
                }
                if (!map.containsKey(b)) {
                    map.put(b, idx);
                    idx++;
                }
                sb.append(union(map.get(a), map.get(b))).append("\n");
            }
        }
        System.out.println(sb);
    }

    private static int find(int a) {
        if (a == parent[a]) {
            return a;
        }
        return parent[a] = find(parent[a]);
    }

    private static int union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            int res = size[rootA] + size[rootB];
            parent[rootB] = rootA;
            size[rootA] = res;
            return res;
        }

        return size[rootA];
    }
}