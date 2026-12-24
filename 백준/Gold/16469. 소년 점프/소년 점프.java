import java.util.*; import java.io.*;

class Solution {

    final int[] dy = {-1, 0, 1, 0};
    final int[] dx = {0, 1, 0, -1};
    final int INF = 1_000_000_000;
    int[][][] dist;
    char[][] maze;
    int r, c;
    
    public int[] solution(int r, int c, char[][] maze, int[][] villains) {
        dist = new int[3][r][c];
        this.maze = maze;
        this.r = r;
        this.c = c;
        for (int i = 0; i < 3; i++) {
        	bfs(i, villains[i][0] - 1, villains[i][1] - 1);    
        }

        int minTime = INF;
        int count = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (dist[0][i][j] == 0 || dist[1][i][j] == 0 || dist[2][i][j] == 0) continue;
                
                int meetingTime = Math.max(Math.max(dist[0][i][j], dist[1][i][j]), dist[2][i][j]) - 1;
                if (minTime > meetingTime) {
                    minTime = meetingTime;
                    count = 0;
                    count++;
                } else if (minTime == meetingTime) {
                    count++;
                }
            }
        }
		       
        int[] answer = new int[]{minTime, count};
        return minTime == INF ? new int[] {-1} : answer;
    }

    private void bfs(int idx, int y, int x) {
        Queue<Pos> q = new ArrayDeque<>();
        dist[idx][y][x] = 1;
        q.offer(new Pos(y, x));

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int d = 0; d < 4; d++) {
                int ny = cur.y + dy[d];
                int nx = cur.x + dx[d];

                if (ny < 0 || ny >= r || nx < 0 || nx >= c) continue;
                if (maze[ny][nx] == '1') continue;
                if (dist[idx][ny][nx] != 0) continue;

                dist[idx][ny][nx] = dist[idx][cur.y][cur.x] + 1;
                q.offer(new Pos(ny, nx));
            }
        }
    }

    static class Pos {
        int y, x;
        Pos (int y, int x) {
            this.y = y;
            this.x = x;
        }
    }
}


// ---- 입출력 코드 ----
public class Main {
    static byte[] __cib_d;
    static int __cib_p, __cib_n;
    static RuntimeException __cib_fail() { return new RuntimeException("__cib_input"); }
    static boolean __cib_ws(byte c) { return c == ' ' || c == '\n' || c == '\r' || c == '\t'; }
    static boolean __cib_more() {
        while (__cib_p < __cib_n && __cib_ws(__cib_d[__cib_p])) __cib_p++;
        return __cib_p < __cib_n;
    }
    static String __cib_tok() {
        if (!__cib_more()) throw __cib_fail();
        int s = __cib_p;
        while (__cib_p < __cib_n && !__cib_ws(__cib_d[__cib_p])) __cib_p++;
        return new String(__cib_d, s, __cib_p - s, java.nio.charset.StandardCharsets.UTF_8);
    }
    static long __cib_ll() {
        if (!__cib_more()) throw __cib_fail();
        boolean neg = false;
        if (__cib_d[__cib_p] == '-' || __cib_d[__cib_p] == '+') neg = __cib_d[__cib_p++] == '-';
        if (__cib_p >= __cib_n || __cib_ws(__cib_d[__cib_p])) throw __cib_fail();
        long v = 0;
        while (__cib_p < __cib_n && !__cib_ws(__cib_d[__cib_p])) {
            int c = __cib_d[__cib_p++] - '0';
            if (c < 0 || c > 9) throw __cib_fail();
            v = v * 10 - c;
        }
        return neg ? v : -v;
    }
    static int __cib_int() { return (int) __cib_ll(); }
    static double __cib_dbl() { return Double.parseDouble(__cib_tok()); }
    static void __cib_nl() {
        if (__cib_p > 0 && __cib_d[__cib_p - 1] != '\n') {
            while (__cib_p < __cib_n && __cib_d[__cib_p] != '\n') __cib_p++;
            if (__cib_p < __cib_n) __cib_p++;
        }
        for (;;) {
            int q = __cib_p;
            while (q < __cib_n && __cib_d[q] != '\n' && __cib_ws(__cib_d[q])) q++;
            if (q < __cib_n && __cib_d[q] == '\n') __cib_p = q + 1;
            else break;
        }
    }
    static String __cib_line() {
        if (__cib_p >= __cib_n) throw __cib_fail();
        int e = __cib_p;
        while (e < __cib_n && __cib_d[e] != '\n') e++;
        String s = new String(__cib_d, __cib_p, e - __cib_p, java.nio.charset.StandardCharsets.UTF_8);
        __cib_p = e;
        return s.trim();
    }
    static String[] __cib_rest() {
        String s = __cib_line();
        return s.isEmpty() ? new String[0] : s.split("\\s+");
    }
    static boolean __cib_has() {
        int q = __cib_p;
        while (q < __cib_n && __cib_ws(__cib_d[q])) q++;
        return q < __cib_n;
    }

    public static void main(String[] __cib_a) throws Exception {
        java.io.InputStream __cib_in = System.in;
        java.io.ByteArrayOutputStream __cib_b = new java.io.ByteArrayOutputStream();
        byte[] __cib_buf = new byte[1 << 16];
        int __cib_k0;
        while ((__cib_k0 = __cib_in.read(__cib_buf)) > 0) __cib_b.write(__cib_buf, 0, __cib_k0);
        __cib_d = __cib_b.toByteArray();
        __cib_n = __cib_d.length;
        StringBuilder __cib_o = new StringBuilder();
        int __cib_cases = 0;
        {
            int __cib_v0 = 0;
            int __cib_v1 = 0;
            char[][] __cib_v2 = null;
            int[][] __cib_v3 = null;
            try {
                __cib_v0 = __cib_int();
                __cib_v1 = __cib_int();
                __cib_v2 = new char[(int) (__cib_v0)][]; for (int __cib_i = 0; __cib_i < __cib_v2.length; __cib_i++) __cib_v2[__cib_i] = __cib_tok().toCharArray();
                __cib_v3 = new int[(int) (3)][(int) (2)]; for (int[] __cib_r : __cib_v3) for (int __cib_j = 0; __cib_j < __cib_r.length; __cib_j++) __cib_r[__cib_j] = __cib_int();
            } catch (RuntimeException __cib_e) {
                throw __cib_fail();
            }
            int[] __cib_r = new Solution().solution(__cib_v0, __cib_v1, __cib_v2, __cib_v3);
            if (__cib_cases++ > 0) __cib_o.append('\n');
            for (int __cib_j = 0; __cib_j < __cib_r.length; __cib_j++) {
                if (__cib_j > 0) __cib_o.append("\n");
                __cib_o.append(__cib_r[__cib_j]);
            }
        }
        if (__cib_cases > 0) __cib_o.append('\n');
        System.out.print(__cib_o);
        System.out.flush();
    }
}
