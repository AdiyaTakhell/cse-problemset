package graphalgorithm.labyrinth;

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
        int rows = r.nextInt();
        int cols = r.nextInt();

        ArrayList<ArrayList<Character>> maze = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            maze.add(new ArrayList<>());
        }
        int startRow = -1;
        int startCol = -1;
        int targetRow = -1;
        int targetCol = -1;

        for (int row = 0; row < rows; row++) {
            String line = r.next();
            for (int col = 0; col < cols; col++) {
                char cell = line.charAt(col);
                maze.get(row).add(cell);

                if (cell == 'A') {
                    startRow = row;
                    startCol = col;
                }
                if (cell == 'B') {
                    targetRow = row;
                    targetCol = col;
                }
            }
        }

        int[] rowChange = { -1, 1, 0, 0 };
        int[] colChange = { 0, 0, -1, 1 };
        char[] directions = { 'U', 'D', 'L', 'R' };

        boolean[][] visited = new boolean[rows][cols];
        char[][] cameFrom = new char[rows][cols];

        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] { startRow, startCol });
        visited[startRow][startCol] = true;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            if (row == targetRow && col == targetCol) {
                break;
            }
            for (int dirIndex = 0; dirIndex < 4; dirIndex++) {
                int nextRow = row + rowChange[dirIndex];
                int nextCol = col + colChange[dirIndex];
                if (nextRow < 0 || nextCol < 0 || nextRow >= rows || nextCol >= cols) {
                    continue;
                }
                if (visited[nextRow][nextCol] || maze.get(nextRow).get(nextCol) == '#') {
                    continue;
                }
                visited[nextRow][nextCol] = true;
                cameFrom[nextRow][nextCol] = directions[dirIndex];
                queue.add(new int[] { nextRow, nextCol });
            }

        }
        if (!visited[targetRow][targetCol]) {
            pw.println("NO");
        } else {
            StringBuilder path = new StringBuilder();
            int row = targetRow;
            int col = targetCol;
            while (row != startRow || col != startCol) {
                char move = cameFrom[row][col];
                path.append(move);

                if (move == 'U')
                    row++;
                else if (move == 'D')
                    row--;
                else if (move == 'L')
                    col++;
                else
                    col--;
            }
            path.reverse();
            pw.println("YES");
            pw.println(path.length());
            pw.println(path);
        }

        pw.close();
    }
}