import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    private static int n;
    private static int[] dp;
    private static int[] next;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        n = Integer.parseInt(br.readLine());
        dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        next = new int[n + 1];
        dfs(n);
        sb.append(dp[n]).append("\n");
        int x = n;
        sb.append(n).append(" ");
        while (x != 1) {
            sb.append(next[x]).append(" ");
            x = next[x];
        }
        System.out.println(sb);
    }

    private static int dfs(int num) {
        if (num == 1) {
            return dp[1] = 0;
        }
        if (dp[num] != Integer.MAX_VALUE) {
            return dp[num];
        }

        if (num % 3 == 0) {
            dp[num] = Math.min(dp[num], dfs(num / 3) + 1);
            if (dp[num] == dfs(num / 3) + 1) {
                next[num] = num / 3;
            }
        }
        if (num % 2 == 0) {
            dp[num] = Math.min(dp[num], dfs(num / 2) + 1);
            if (dp[num] == dfs(num / 2) + 1) {
                next[num] = num / 2;
            }
        }
        if (num > 1) {
            dp[num] = Math.min(dp[num], dfs(num - 1) + 1);
            if (dp[num] == dfs(num - 1) + 1) {
                next[num] = num - 1;
            }
        }

        return dp[num];
    }
}