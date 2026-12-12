// incomplete

package contests.Div3_11_dec_26;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FMonkeyJumps {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();

            int[] h = new int[n+1];
            for (int i=0; i<n; i++) h[i] = sc.nextInt();

            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i=0; i<n; i++) adj.add(new ArrayList<>());
            for (int i=0; i<m; i++){
                int u = sc.nextInt() - 1;
                int v = sc.nextInt() - 1;

                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            Queue<Integer> q = new LinkedList<>();
            long[] jumps = new long[n];
            Arrays.fill(jumps, -1);
            jumps[s-1] = 0;
            q.offer(s - 1);

            while (! q.isEmpty()) {
                
                int curr = q.poll();

                for (int nb : adj.get(curr)){

                    if (h[nb] <= h[curr] && (jumps[curr] + 1 < jumps[nb] || jumps[nb] == -1)){

                        jumps[nb] = jumps[curr] + 1;
                        q.offer(nb);
                    }

                    for (int nbOfNb : adj.get(nb)){

                        if (h[curr] >= h[nb] && h[nbOfNb] - h[curr] <= h[curr] - h[nb] && (jumps[curr] + 1 < jumps[nbOfNb] || jumps[nbOfNb] == -1)){
                            jumps[nbOfNb] = jumps[curr] + 1;
                            q.offer(nbOfNb);
                        }
                    }
                    
                }
            }

            for (int i=0; i<n; i++){

                System.out.print(jumps[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}