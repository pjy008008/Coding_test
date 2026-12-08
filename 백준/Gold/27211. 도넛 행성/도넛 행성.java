import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    private static int n, m;
    private static int[][] map;
    private static int[] dx = {0, 0, 1, -1};
    private static int[] dy = {1, -1, 0, 0};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        map = new int[n + 2][m + 2];
        for (int i = 1; i <= n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= m; j++) {
                int x = Integer.parseInt(st.nextToken());
                map[i][j] = x;
            }
        }

        int res = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (bfs(j, i)) {
                    res++;
                }
            }
        }
        System.out.println(res);
    }

    private static boolean bfs(int x, int y) {
        if (map[y][x] == 1) {
            return false;
        }

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{x, y});
        map[y][x] = 1;

        while (!q.isEmpty()) {
            int[] pos = q.poll();
            int cx = pos[0];
            int cy = pos[1];

            for (int dir = 0; dir < 4; dir++) {
                int nx = cx + dx[dir];
                int ny = cy + dy[dir];

                if (nx == 0) nx = m;
                else if (nx == m + 1) nx = 1;

                if (ny == 0) ny = n;
                else if (ny == n + 1) ny = 1;

                if (map[ny][nx] == 0) {
                    map[ny][nx] = 1;
                    q.offer(new int[]{nx, ny});
                }

            }
        }
        return true;
    }
}