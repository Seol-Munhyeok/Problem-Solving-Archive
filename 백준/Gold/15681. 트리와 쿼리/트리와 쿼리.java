import java.io.*;
import java.util.*;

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
    
    static int N, R, Q;
    static int[] parentTree, size;
    static List<Integer>[] graph;
    
    static void makeTree(int cur, int parent) {
    	for (int next : graph[cur]) {
    		if (next != parent) {
    			parentTree[next] = cur;
    			makeTree(next, cur);
    		}
    	}
    }
    
    static int countSubtreeNodes(int cur) {
    	size[cur] = 1;
    	
    	for (int next : graph[cur]) {
    		if (next == parentTree[cur]) continue;
    		
    		size[cur] += countSubtreeNodes(next);
    	}
    	
    	return size[cur];
    }
    
    public static void main(String[] args) throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        sb = new StringBuilder();
        
        N = nextInt(); R = nextInt(); Q = nextInt();
        graph = new List[N + 1];
        for (int i = 0; i <= N; i++) graph[i] = new ArrayList<>();
        
        for (int i = 0; i < N - 1; i++) {
        	int u = nextInt(), v = nextInt();
        	graph[u].add(v);
        	graph[v].add(u);
        }
        
        parentTree = new int[N + 1];
        parentTree[R] = -1;
        makeTree(R, -1);
        
        size = new int[N + 1];
        countSubtreeNodes(R);
        
        for (int i = 0; i < Q; i++) {
        	int u = nextInt();
        	sb.append(size[u]).append("\n");
        }
        
        System.out.println(sb);
    }
}
