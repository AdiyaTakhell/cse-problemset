package graphalgorithm.countingRooms;
import java.io.*;
import java.util.*;

public class Main {

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
            tokenizer = null;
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

        public long nextLong() {
            return Long.parseLong(next());
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }
    }

    static InputReader r = new InputReader(System.in);
    static PrintWriter pw = new PrintWriter(System.out);

    public static void main(String[] args) {
        int n = r.nextInt();
        int m = r.nextInt();
        char buildings[][] = new char[n][m];
        for (int i = 0; i < n; i++) {
            String line = r.next();
            for (int j = 0; j < m; j++) {
                buildings[i][j] = line.charAt(j);
            }
        }
        int build = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (buildings[i][j] == '.') {
                    build++;
                    dfs(i, j, buildings);
                }

            }
        }
        pw.println(build);

        pw.close();
    }

    private static void dfs(int row, int col, char[][] buildings) {
        if (row < 0 || row >= buildings.length || col < 0 || col >= buildings[0].length || buildings[row][col] == '#') {
            return;
        }
        buildings[row][col] = '#';
        dfs(row + 1, col, buildings);
        dfs(row - 1, col, buildings);
        dfs(row, col + 1, buildings);
        dfs(row, col - 1, buildings);
    }
}