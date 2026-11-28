import java.util.*;

public class BFSTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        sc.close();
    }

    public static void bfsTraversal(List<List<Integer>> adj, int n, int m, int source) {
        Queue<Integer> q = new LinkedList<>();
        
        int[] dist = new int[n]; 
        Arrays.fill(dist, -1);
        
        q.offer(source);
        dist[source] = 0;
        
        while (!q.isEmpty()) {
            int u = q.poll();
            
            for (int i = 0; i < adj.get(u).size(); i++) {
                int v = adj.get(u).get(i); 
                
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.offer(v);
                }
            }
        }
    }
}