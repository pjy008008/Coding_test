import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    private static int[] dx = {0, 0, 1, -1};
    private static int[] dy = {1, -1, 0, 0};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][] map = new int[n][m];
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int cnt = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (map[i][j] == 0 || visited[i][j]) {
                    continue;
                }
                cnt++;
                int temp=1;
                Queue<int[]> q = new LinkedList<>();
                visited[i][j] = true;
                q.offer(new int[]{i, j});
                while (!q.isEmpty()) {
                    int[] pos = q.poll();
                    int cx = pos[1];
                    int cy = pos[0];
                    for (int dir = 0; dir < 4; dir++) {
                        int nx = cx + dx[dir];
                        int ny = cy + dy[dir];
                        if (0 <= nx && nx < m && 0 <= ny && ny < n && !visited[ny][nx]) {
                            if (map[ny][nx] == 1) {
                                visited[ny][nx] = true;
                                q.offer(new int[]{ny, nx});
                                temp++;
                            }
                        }
                    }
                }
                max = Math.max(max, temp);
            }
        }
        System.out.println(cnt);
        System.out.println(max);
    }
}