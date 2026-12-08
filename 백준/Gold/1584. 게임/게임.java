import java.util.*;
import java.io.*;

public class Main {
	static BufferedReader br;
	static StringTokenizer st;
	
	static String next() throws Exception {
		while (st == null || !st.hasMoreTokens()) {
			st = new StringTokenizer(br.readLine());
		}
		return st.nextToken();
	}
	
	static int nextInt() throws Exception {
		return Integer.parseInt(next());
	}
	
	static final int INF = 1_000_000_000;
	static final int[] dy = {-1, 0, 1, 0};
	static final int[] dx = {0, 1, 0, -1};
	static int N, M;
	static int[][] map, visited;
	
	static void bfs() {
		Deque<int[]> dq = new ArrayDeque<>();
		dq.addFirst(new int[] {0, 0});
		visited[0][0] = 0;
		
		while (!dq.isEmpty()) {
			int[] cur = dq.pollFirst();
			int y = cur[0], x = cur[1];
			int curCost = visited[y][x];
			
			if (y == 500 && x == 500) return;
			
			for (int d = 0; d < 4; d++) {
				int ny = y + dy[d], nx = x + dx[d];
				if (ny >= 501 || ny < 0 || nx >= 501 || nx < 0) continue;
				if (map[ny][nx] == 2) continue;
				
				int w = (map[ny][nx] == 1) ? 1 : 0;
				int nCost = curCost + w;
				
				if (visited[ny][nx] > nCost) {
					visited[ny][nx] = nCost;
					if (w == 0) dq.addFirst(new int[] {ny, nx});
					else dq.addLast(new int[] {ny, nx});
				}
			}
		}
	}
	
	public static void main(String[] args) throws Exception {
		br = new BufferedReader(new InputStreamReader(System.in));
		
		map = new int[501][501];  // 0=안전, 1=위험, 2=죽음
		visited = new int[501][501];
		for (int i = 0; i < 501; i++) Arrays.fill(visited[i], INF);
		
		N = nextInt();
		for (int r = 0; r < N; r++) {
			int x1 = nextInt(), y1 = nextInt();
			int x2 = nextInt(), y2 = nextInt();
			int sy = Math.min(y1, y2), ey = Math.max(y1, y2);
			int sx = Math.min(x1, x2), ex = Math.max(x1, x2);
			for (int y = sy; y <= ey; y++) {
				for (int x = sx; x <= ex; x++) {
					map[y][x] = 1;
				}
			}
		}
		
		M = nextInt();
		for (int r = 0; r < M; r++) {
			int x1 = nextInt(), y1 = nextInt();
			int x2 = nextInt(), y2 = nextInt();
			int sy = Math.min(y1, y2), ey = Math.max(y1, y2);
			int sx = Math.min(x1, x2), ex = Math.max(x1, x2);
			for (int y = sy; y <= ey; y++) {
				for (int x = sx; x <= ex; x++) {
					map[y][x] = 2;
				}
			}
		}
		
		bfs();
		
		int answer = visited[500][500];
		System.out.println(answer == INF ? -1 : answer);
	}
}
