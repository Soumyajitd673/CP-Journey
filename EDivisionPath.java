import java.util.Arrays;
import java.util.Scanner;

public class EDivisionPath {

    static class Node {
    
        int x;
        int y;

        Node(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            Node[] nodes = new Node[n];
            for (int i=0; i<n; i++){
                int x = sc.nextInt() - 1;
                int y = sc.nextInt() - 1;
                nodes[i] = new Node(x, y);
            }

            Arrays.sort(nodes, (a, b) -> {
                if (a.x == b.x) return Integer.compare(b.y, a.y);
                return Integer.compare(b.x, a.x);
            });

            boolean[] vis = new boolean[n];
            int maxPath = 0;

            for (int i=0; i<n; i++){
                vis[i] = true;
                maxPath = Math.max(maxPath, dfs(i, nodes, vis));
            }

            System.out.println(maxPath);
        }

        sc.close();
    }

    private static int dfs(int curr, Node[] nodes, boolean[] vis){

        int maxPath = 0;

        for (int i=curr+1; i<nodes.length; i++){

            if (nodes[curr].y >= nodes[i].y){
                vis[i] = true;
                maxPath = Math.max(maxPath, dfs(i, nodes, vis));
            }
        }

        vis[curr] = false;

        return maxPath + 1;
    }
}