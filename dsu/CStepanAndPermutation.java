// codeforces - 2244C

package dsu;
import java.util.Scanner;

public class CStepanAndPermutation {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            int[] arr = new int[n];
            for (int i=0; i<n; i++) arr[i] = sc.nextInt();


            int[] parent = new int[n+1];
            int[] size = new int[n+1];
            
            for (int i=1; i<n+1; i++){
                parent[i] = i;
                size[i] = 1;
            }

            for (int i=1; i<n+1; i++){

                if (i + x <= n){
                    union(i, i + x, parent, size);
                }

                if (i + y <= n){
                    union(i, i + y, parent, size);
                }
            }

            boolean flag = true;

            for (int i=0; i<n; i++){

                if (findRoot(arr[i], parent) != findRoot(i + 1, parent)){
                    flag = false;
                    break;
                }
            }

            if (flag){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }

        sc.close();
    }

    private static int findRoot(int node, int[] parent){

        if (node == parent[node]) return node;

        parent[node] = findRoot(parent[node], parent);
        return parent[node];
    }

    private static void union(int node1, int node2, int[] parent, int[] size){

        int root1 = findRoot(node1, parent);
        int root2 = findRoot(node2, parent);

        if (size[root2] > size[root1]){
            int temp = root1;
            root1 = root2;
            root2 = temp;
        }

        parent[root2] = root1;
        size[root1] += size[root2];
        size[root2] = 0;
    }
}