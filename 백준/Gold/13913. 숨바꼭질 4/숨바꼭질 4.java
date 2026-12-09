import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int[] dist = new int[200001];
        int[] next = new int[200001];
        Queue<Position> q = new LinkedList<>();
        q.offer(new Position(n, 1));
        dist[n] = 1;
        while (!q.isEmpty()) {
            Position pos = q.poll();
            if (pos.pos == k) {
                break;
            }
            if (pos.pos + 1 <= 100000 && dist[pos.pos + 1] == 0) {
                dist[pos.pos + 1] = pos.dist + 1;
                next[pos.pos + 1] = pos.pos;
                q.offer(new Position(pos.pos + 1, dist[pos.pos + 1]));
            }
            if (pos.pos - 1 >= 0 && dist[pos.pos - 1] == 0) {
                dist[pos.pos - 1] = pos.dist + 1;
                next[pos.pos - 1] = pos.pos;
                q.offer(new Position(pos.pos - 1, dist[pos.pos - 1]));
            }
            if (pos.pos * 2 <= 110000 && dist[pos.pos * 2] == 0) {
                dist[pos.pos * 2] = pos.dist + 1;
                next[pos.pos * 2] = pos.pos;
                q.offer(new Position(pos.pos * 2, dist[pos.pos * 2]));
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dist[k] - 1).append("\n");
        List<Integer> list = new ArrayList<>();
        int x = k;
        list.add(x);
        while (x != n) {
            x = next[x];
            list.add(x);
        }
        for (int i = list.size() - 1; i >= 0; i--) {
            sb.append(list.get(i)).append(" ");
        }
        System.out.println(sb);
    }

    static class Position {
        int pos;
        int dist;

        Position(int pos, int dist) {
            this.pos = pos;
            this.dist = dist;
        }
    }
}