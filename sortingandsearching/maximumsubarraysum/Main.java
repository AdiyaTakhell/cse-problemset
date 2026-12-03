package sortingandsearching.maximumsubarraysum;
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
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = r.nextInt();
        }
        long globalSum = Integer.MIN_VALUE;
        long currentSum = 0;
        for (int i = 0; i < n; i++) {
            currentSum+=array[i];
            currentSum = Math.max(currentSum, array[i]);
            globalSum = Math.max(currentSum, globalSum);          

            
        }
        pw.println(globalSum);

        pw.close();
    }
}