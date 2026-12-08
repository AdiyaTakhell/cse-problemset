import java.io.*;
import java.util.*;

public class Main {

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
        }

        String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }
    }

    static InputReader r = new InputReader(System.in);
    static PrintWriter pw = new PrintWriter(System.out);

    public static void main(String[] args) {
        int n = r.nextInt();
        int m = r.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++)
            graph.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            int a = r.nextInt();
            int b = r.nextInt();
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);
        boolean[] visited = new boolean[n + 1];

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        visited[1] = true;
        queue.add(1);

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            if (cur == n)
                break; // early exit
            for (int nxt : graph.get(cur)) {
                if (!visited[nxt]) {
                    visited[nxt] = true;
                    parent[nxt] = cur;
                    queue.add(nxt);
                }
            }
        }

        if (!visited[n]) {
            pw.println("IMPOSSIBLE");
        } else {
            List<Integer> path = new ArrayList<>();
            for (int cur = n; cur != -1; cur = parent[cur])
                path.add(cur);
            Collections.reverse(path);

            pw.println(path.size());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                if (i > 0)
                    sb.append(' ');
                sb.append(path.get(i));
            }
            pw.println(sb);
        }
        pw.close();
    }
}