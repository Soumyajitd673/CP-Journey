// codeforces - 2248B

// Core idea : as all numbers are distinct there are no common elements in a and b.
// b needs to be constructed entirely. So, there must exists one element less than b[i] and one greater than b[i].
// no element in a can be used twice. So, n >= 2 * m.
// for i th smallest element in b there must exists atleast i element smaller than b[i] in a
// for i th largest element in b there must exists atleat i element greater than b[i] in a

// Solution Link : https://www.youtube.com/watch?v=IHOHTaOK6-0


package sorting;
import java.util.Arrays;
import java.util.Scanner;

public class BMergeToMatch {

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

            if (n < 2 * m){
                System.out.println("NO");
                continue;
            }

            Arrays.sort(a);
            Arrays.sort(b);
 
            int left = 0;
            boolean flag = false;


            for (int i=0; i<m; i++){

                int right = n - 1;
                int idx = -1;

                while (left <= right) {
                    
                    int mid = (left + right) / 2;

                    if (a[mid] <= b[i]){
                        idx = mid;
                        left = mid + 1;
                    }
                    else{
                        right = mid - 1;
                    }
                }

                if ((idx < i) || (n - idx - 1 < m - i)){
                    flag = true;
                    break;
                }

                left = idx;
            }

            if (flag){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }
        }

        sc.close();
    }
}