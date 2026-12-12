import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    private static int n, c;
    private static long[] weights;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        weights = new long[n];
        for (int i = 0; i < n; i++) {
            weights[i] = Long.parseLong(st.nextToken());
        }

        int mid = n / 2;
        List<Long> left = new ArrayList<>();
        List<Long> right = new ArrayList<>();
        makeSubset(0, mid, 0, left);
        makeSubset(mid, n, 0, right);

        Collections.sort(right);

        int res = 0;
        for (Long x : left) {
            res += upperbound(0, right.size(), c-x, right);
        }
        System.out.println(res);
    }

    private static void makeSubset(int idx, int end, long sum, List<Long> set) {
        if (sum > c) {
            return;
        }
        if (idx == end) {
            set.add(sum);
            return;
        }
        makeSubset(idx + 1, end, sum, set);
        makeSubset(idx + 1, end, sum + weights[idx], set);
    }

    private static int upperbound(int start, int end, long goal, List<Long> set) {
        if (start >= end) {
            return start;
        }
        int mid = (start + end) / 2;
        long value = set.get(mid);
        if (value <= goal) {
            return upperbound(mid + 1, end, goal, set);
        }else{
            return upperbound(0, mid, goal, set);
        }
    }
}