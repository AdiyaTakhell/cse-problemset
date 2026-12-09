
import java.io.*;
import java.util.*;

public class Main {

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ');

            int num = 0;
            while (c > ' ') {
                num = num * 10 + c - '0';
                c = read();
            }
            return num;
        }
    }

    public static void main(String[] args) throws Exception {

        FastScanner fs = new FastScanner(System.in);
        StringBuilder sb = new StringBuilder();

        int n = fs.nextInt();
        int m = fs.nextInt();

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            int x = fs.nextInt();
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        for (int i = 0; i < m; i++) {

            int x = fs.nextInt();
            Integer price = map.floorKey(x);

            if (price == null) {
                sb.append(-1).append('\n');
            } else {
                sb.append(price).append('\n');

                int count = map.get(price);

                if (count == 1) {
                    map.remove(price);
                } else {
                    map.put(price, count - 1);
                }
            }
        }

        System.out.print(sb);
    }
}
