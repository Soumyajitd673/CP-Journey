// codeforces - 978C

package binary_search;
import java.util.Scanner;

public class CLetters {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        long[] a = new long[n];
        for (int i=0; i<n; i++) a[i] = sc.nextLong();

        long[] prefixSum = new long[n];
        prefixSum[0] = a[0];

        for (int i=1; i<n; i++) prefixSum[i] = prefixSum[i-1] + a[i]; 
        
        for (int i=0; i<m; i++){

            long b = sc.nextLong();

            int left = 0;
            int right = n-1;

            int dorm = Integer.MAX_VALUE;

            while (left <= right){

                int mid = (right + left) / 2;

                if (prefixSum[mid] < b){
                    left = mid + 1;
                }
                else{
                    dorm = Math.min(dorm, mid);
                    right = mid - 1;
                }
            }

            long roomNo = b - ((dorm == 0) ? 0 : prefixSum[dorm-1]);

            System.out.println((dorm + 1) + " " + roomNo);
        }

        sc.close();
    }
}