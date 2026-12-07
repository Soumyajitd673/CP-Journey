// codeforces - 2197B

package two_pointers;
import java.util.Scanner;

public class BArrayAndPermutation {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] p = new int[n];
            int[] a = new int[n];

            for (int i=0; i<n; i++) p[i] = sc.nextInt();
            for (int i=0; i<n; i++) a[i] = sc.nextInt();

            int p1 = 0;
            int p2 = 0;

            while (p1 < n && p2 < n){

                if (p[p1] == a[p2]){
                    p2 ++;
                }
                else{
                    p1 ++;
                }
            }

            if (p2 == n){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }

        sc.close();
    }
}