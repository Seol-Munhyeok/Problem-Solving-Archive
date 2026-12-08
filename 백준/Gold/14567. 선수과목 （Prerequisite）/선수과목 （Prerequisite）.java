import java.util.*;
import java.io.*;

public class Main {
	static BufferedReader br;
	static StringTokenizer st;
	static StringBuilder sb;
	
	static String next() throws Exception {
		while (st == null || !st.hasMoreTokens()) {
			st = new StringTokenizer(br.readLine());
		}
		return st.nextToken();
	}
	
	static int nextInt() throws Exception {
		return Integer.parseInt(next());
	}
	
	static int N, M;
	static List<Integer>[] adj;
	
	public static void main(String[] args) throws Exception {
		br = new BufferedReader(new InputStreamReader(System.in));
		sb = new StringBuilder();
		
		N = nextInt(); M = nextInt();
		adj = new List[N + 1];
		for (int i = 0; i <= N; i++) adj[i] = new ArrayList<>();
		
		int[] indegree = new int[N + 1];
		for (int i = 0; i < M; i++) {
			int a = nextInt(), b = nextInt();
			adj[a].add(b);
			indegree[b]++;
		}
		
		Queue<Integer> q = new ArrayDeque<>();
		for (int i = 1; i <= N; i++) {
			if (indegree[i] == 0) q.add(i);
		}
		
		int[] answer = new int[N + 1];
		int cnt = 0;
		while (!q.isEmpty()) {
			int size = q.size();
			cnt++;
			
			for (int r = 0; r < size; r++) {
				int cur = q.poll();
				answer[cur] = cnt;
				for (int next : adj[cur]) {
					indegree[next]--;
					if (indegree[next] == 0) q.add(next); 
				}
			}
		}
		
		for (int i = 1; i <= N; i++) {
			sb.append(answer[i]).append(" ");
		}
		
		System.out.println(sb);
	}
}
