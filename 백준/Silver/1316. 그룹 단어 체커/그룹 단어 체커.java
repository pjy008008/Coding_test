import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int count = 0;

        for (int i = 0; i < n; i++) {
            String str = br.readLine();

            boolean[] visited = new boolean[26];
            boolean isGroup = true;
            char prev = ' ';

            for (int j = 0; j < str.length(); j++) {
                char cur = str.charAt(j);

                if (prev != cur) {
                    if (visited[cur - 'a']) {
                        isGroup = false;
                        break;
                    }

                    visited[cur - 'a'] = true;
                    prev = cur;
                }
            }

            if (isGroup) {
                count++;
            }
        }

        System.out.println(count);
    }
}