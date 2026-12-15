// codeforces - 2268A

package two_pointers;
import java.util.Scanner;

public class AKIsImportant {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i=0; i<n; i++) a[i] = sc.nextInt();


            int l = k - 1;
            int r = n - k;
            long res = 0;

            while (l < n && r > -1) {
                
                if (l == r){
                    res += a[l];
                    a[l] = -1;
                    l ++;
                    r --;
                }
                else if (a[l] > a[r]){
                    res += a[l];
                    a[l] = -1;
                    if (l > r) r --;
                    l ++;
                }
                else{
                    res += a[r];
                    a[r] = -1;
                    if (l > r) l ++;
                    r --;
                }

                while (l < n && a[l] == -1) {
                    l ++;
                }

                while (r > -1 && a[r] == -1) {
                    r --;
                }
            }

            System.out.println(res);
        }

        sc.close();
    }
}