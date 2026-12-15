import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static int[][] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for (int test = 0; test < t; test++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            dp = new int[30][30];
            sb.append(comb(m, n)).append("\n");
        }
        System.out.println(sb);
    }

    private static int comb(int m, int n) {
        if (n == 0 || n == m) {
            return 1;
        }
        if (dp[m][n] == 0) {
            dp[m][n] = comb(m - 1, n - 1) + comb(m - 1, n);
        }
        return dp[m][n];
    }
}