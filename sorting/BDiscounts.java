// codeforces - 2143B



package sorting;
import java.util.Arrays;
import java.util.Scanner;

public class BDiscounts {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] a = new int[n];
            int[] b = new int[m];

            for (int i=0; i<n; i++) a[i] = sc.nextInt();
            for (int i=0; i<m; i++) b[i] = sc.nextInt();

            Arrays.sort(a);
            Arrays.sort(b);

            int start = n - 1;
            long cost = 0;

            for (int x : b){

                if (start - x + 1 < 0) break;

                for (int i=0; i<x-1; i++){
                    cost += a[start-i];
                }

                start -= x;
            }

            for (int i=start; i>=0; i--){
                cost += a[i];
            }

            System.out.println(cost);
        }

        sc.close();
    }
}