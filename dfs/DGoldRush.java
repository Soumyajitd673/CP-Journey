// codeforces - 1829D

// mistake - implemented bfs using first
// problem - multiple overlapping paths repeatedly added to the queue in bfs which gave TLE
// solution - dfs explores one path at a time. once the target is reached other paths are not cheked.

package dfs;
import java.util.Scanner;

public class DGoldRush {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();

            if (dfs(n, m)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }

        sc.close();
    }

    private static boolean dfs(int n, int m){

        if (n == m) return true;
        if (n < m || n % 3 != 0) return false;

        return dfs(n/3, m) || dfs(2*n/3, m);
    }
}