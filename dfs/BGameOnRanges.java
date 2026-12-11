// codeforces - 1623B

// core idea -> the initial interval is [1, n] take it as a root node of a tree.
// for interval [l, r] the left child is [l, d-1] and right child is [d+1, r]
// approach -> for interval [l, r] fix l and try to find biggest interval possible inside [l, r] say [l, r_dash]
// dfs call for left child [l, r_dash] , right child [r_dash + 2, r] if possible and d = r_dash + 1
// if r_dash doesnot exists that implies d = l which means dfs call for only right child [l+1, r]
// for and interval [x, x] there is only one possible d = x

package dfs;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class BGameOnRanges {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();

           ArrayList<PriorityQueue<Integer>> list = new ArrayList<>();
            for (int i=0; i<n+1; i++) list.add(new PriorityQueue<>((a, b) -> Integer.compare(b, a)));

            for (int i=0; i<n; i++){
                int l = sc.nextInt();
                int r = sc.nextInt();
                list.get(l).offer(r);
            }

            list.get(1).poll();
            dfs(1, n, list);

        }

        sc.close();
    }

    private static void dfs(int l, int r, ArrayList<PriorityQueue<Integer>> list){

        if (l == r){
            System.out.println(l + " " + r + " " + l);
            return;
        }

        if (list.get(l).isEmpty()){
            System.out.println(l + " " + r + " " + l);

            list.get(l+1).poll();
            dfs(l+1, r, list);
        }
        else{
            int x = list.get(l).poll();
            System.out.println(l + " " + r + " " + (x+1));

            dfs(l, x, list);

            if (x + 2 <= r) {
                list.get(x+2).poll();
                dfs(x + 2, r, list);
            }
        }
    }
}