import java.util.*; import java.io.*;

class Solution {  
    public int[] solution(int n, int[][] problems, int m, String[] commands) {
        TreeSet<Node> set = new TreeSet<>();
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> answerList = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            int p = problems[i][0];
            int l = problems[i][1];
            set.add(new Node(p, l));
            map.put(p, l);
        }       
        
        for (int i = 0; i < m; i++) {
            String[] cmds = commands[i].split(" ");
            if (cmds[0].equals("recommend")) {
                if (Integer.parseInt(cmds[1]) == 1) {
                    answerList.add(set.last().p);
                } else {
                    answerList.add(set.first().p);
                }
            } else if (cmds[0].equals("add")) {
                int p = Integer.parseInt(cmds[1]);
                int l = Integer.parseInt(cmds[2]);
                set.add(new Node(p, l));
                map.put(p, l);
            } else {
                int p = Integer.parseInt(cmds[1]);
                int l = map.get(p);
                set.remove(new Node(p, l));
                map.remove(p);
            }
        }

        int[] answer = new int[answerList.size()];
        for (int i = 0; i < answerList.size(); i++) {
            answer[i] = answerList.get(i);
        }
        
        return answer;
    }

    static class Node implements Comparable<Node> {
        int p, l;
        Node (int p, int l) {
            this.p = p;
            this.l = l;
        }

        @Override
        public int compareTo(Node o) {
            if (this.l == o.l) {
                return Integer.compare(this.p, o.p);
            }
            return Integer.compare(this.l, o.l);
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
            int[][] __cib_v1 = null;
            int __cib_v2 = 0;
            String[] __cib_v3 = null;
            try {
                __cib_v0 = __cib_int();
                __cib_v1 = new int[(int) (__cib_v0)][(int) (2)]; for (int[] __cib_r : __cib_v1) for (int __cib_j = 0; __cib_j < __cib_r.length; __cib_j++) __cib_r[__cib_j] = __cib_int();
                __cib_v2 = __cib_int();
                __cib_v3 = new String[(int) (__cib_v2)]; for (int __cib_i = 0; __cib_i < __cib_v3.length; __cib_i++) { __cib_nl(); __cib_v3[__cib_i] = __cib_line(); }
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
