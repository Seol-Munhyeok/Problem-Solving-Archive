import java.io.*;
import java.util.*;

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
	
	// 1인 경우는 위, 2인 경우는 아래, 3인 경우는 오른쪽, 4인 경우는 왼쪽
	static final int[] dy = {0, -1, 1, 0, 0};
	static final int[] dx = {0, 0, 0, 1, -1};
	static int R, C, M;
	static Shark[][] arr, temp;
	
	static class Shark {
		int r, c, speed, dir, sz;
		Shark (int speed, int dir, int sz) {
			this.speed = speed;
			this.dir = dir;
			this.sz = sz;
		}
	}
	
	static int fishing(int col) {
		for (int i = 0; i < R; i++) {
			if (arr[i][col] != null) {
				int size = arr[i][col].sz;
				arr[i][col] = null;
				return size;
			}
		}
		return 0;
	}
	
	static void moveOneShark(int y, int x) {
		Shark shark = arr[y][x];
		int speed = shark.speed;
		int dir = shark.dir;
		
		int ny = y;
		int nx = x;
		
		// 상하 이동
		if (dir == 1 || dir == 2) {
			int L = 2 * (R - 1);  // 왕복 주기 (0 ~ R-1 ~ 0)
			// (위치 + 방향)을 1차원 순환 좌표 t로 변환
			/*
			 * t:  0 1 2 3 4 5
			   y:  0 1 2 3 2 1
			   dir:
    			   ↓ ↓ ↓ ↓ ↑ ↑
			 */
			int t = (dir == 2) ? y : (L - y);
			int nt = (t + speed) % L;
			
			if (nt <= R - 1) {
				ny = nt;
				dir = 2;
			} else {
				ny = L - nt;
				dir = 1;
			}
		} else {  // 좌우 이동
			int L = 2 * (C - 1);
			int t = (dir == 3) ? x : (L - x);
			int nt = (t + speed) % L;
			
			if (nt <= C - 1) {
				nx = nt;
				dir = 3;
			} else {
				nx = L - nt;
				dir = 4;
			}
			
		}
		
		shark.dir = dir;
		
		// 최종 위치에 상어가 있으면 크기가 큰 상어만 생존
		if (temp[ny][nx] == null || shark.sz > temp[ny][nx].sz) {
			temp[ny][nx] = shark;
		}
	}
	
	static void moveAllSharks() {
		for (int i = 0; i < R; i++) {
			for (int j = 0; j < C; j++) {
				if (arr[i][j] != null) {
					moveOneShark(i, j);
				}
			}
		}
		
		// temp 배열 arr에 복사 및 초기화
		arr = temp;
		temp = new Shark[R][C];
	}
	
	public static void main(String[] args) throws Exception {
		br = new BufferedReader(new InputStreamReader(System.in));
		
		R = nextInt(); C = nextInt(); M = nextInt();
		arr = new Shark[R][C];
		temp = new Shark[R][C];
		
		for (int i = 0; i < M; i++) {
			int r = nextInt() - 1;
			int c = nextInt() - 1;
			int s = nextInt();
			int d = nextInt();
			int z = nextInt();
			arr[r][c] = new Shark(s, d, z);
		}
		
		int answer = 0;
		for (int c = 0; c < C; c++) {
			answer += fishing(c);
			moveAllSharks();
		}
		
		System.out.println(answer);
	}
}
