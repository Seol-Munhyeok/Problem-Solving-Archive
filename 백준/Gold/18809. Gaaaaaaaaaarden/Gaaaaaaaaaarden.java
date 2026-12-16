import java.io.*;
import java.util.*;

public class Main {

    static int N, M, G, R;
    static int[][] board;
    static List<Pos> candidates = new ArrayList<>();
    static int[] selected;
    static int answer = 0;

    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};

    static class Pos {
        int y, x;

        Pos(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        G = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());

        board = new int[N][M];

        for (int y = 0; y < N; y++) {
            st = new StringTokenizer(br.readLine());

            for (int x = 0; x < M; x++) {
                board[y][x] = Integer.parseInt(st.nextToken());

                if (board[y][x] == 2) {
                    candidates.add(new Pos(y, x));
                }
            }
        }
        selected = new int[candidates.size()];

        dfs(0, 0, 0);

        System.out.println(answer);
    }

    static void dfs(int idx, int g, int r) {
		if (g == G && r == R) {
            answer = Math.max(answer, bfs());
            return;
        }

        if (idx == candidates.size()) return;

        if (g > G || r > R) return;

        if (candidates.size() - idx < (G - g) + (R - r)) return;

        // 미배치
        dfs(idx + 1, g, r);

        // 초록색
        selected[idx] = 1;
        dfs(idx + 1, g + 1, r);

        // 빨간색
        selected[idx] = 2;
        dfs(idx + 1, g, r + 1);

        // 백트래킹
        selected[idx] = 0;
    }

    static int bfs() {
		int[][] visited = new int[N][M];  // 0 미방문 1 초록색 2 빨간색 3 꽃
		int[][] time = new int[N][M];
        Queue<Pos> q = new ArrayDeque<>();

        for (int i = 0; i < candidates.size(); i++) {
            if (selected[i] == 1 || selected[i] == 2) {
                int cy = candidates.get(i).y;
                int cx = candidates.get(i).x;
                q.offer(new Pos(cy, cx));
                visited[cy][cx] = selected[i];
            }
        }

        int flowerCount = 0;
        
        while (!q.isEmpty()) {
            Pos cur = q.poll();
			int num = visited[cur.y][cur.x];

            if (num == 3) continue;
            int nextTime = time[cur.y][cur.x] + 1;
            
            for (int d = 0; d < 4; d++) {
                int ny = cur.y + dy[d];
                int nx = cur.x + dx[d];

                if (ny < 0 || ny >= N || nx < 0 || nx >= M) continue;
                if (visited[ny][nx] == 3) continue;
                if (board[ny][nx] == 0) continue;

                if (visited[ny][nx] == 0) {
                    q.offer(new Pos(ny, nx));
                    visited[ny][nx] = num;
                    time[ny][nx] = nextTime;
                } else if (visited[ny][nx] != num && time[ny][nx] == nextTime) {
                    visited[ny][nx] = 3;
                    flowerCount++;
                }
            }
        }

        return flowerCount;
    }
}