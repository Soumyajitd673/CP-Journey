// codeforces - 2276C

// core idea -> we can get sum of any subarray using prefix sum. say a subarray [l,r] is valid.
// this implies (pre[r] - pre[l-1]) % k = 0
// which further implies pre[r] % k = pre[l-1] % k
// so if we store this value the problem boils down to finding number of pairs (i,j) such that
// pre[i] % k == pre[j] % k  and j - i >= k + 1
// this can be achived by maintaining a frequency hashmap of last elements which we can take
// if we start the subarray from index 0.
// in subsequent iterations we can decreace the frequency and proceed
  

package math;
import java.util.HashMap;
import java.util.Scanner;

public class CSubarrays {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i=0; i<n; i++) a[i] = sc.nextInt();

            int[] pre = new int[n+1];
            pre[0] = 0;
            for (int i=0; i<n; i++) pre[i+1] = (pre[i] + a[i]) % k;

            HashMap<Integer, Integer> map = new HashMap<>();

            for (int i=k+1; i<n+1; i++){
                map.put(pre[i], map.getOrDefault(pre[i], 0) + 1);
            }

            long count = 0;

            for (int i=0; i<n-k; i++){

                count += map.getOrDefault(pre[i], 0);

                map.put(pre[i+k+1], map.get(pre[i+k+1]) - 1);
            }

            System.out.println(count);
        }

        sc.close();
    }
}
