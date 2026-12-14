// codeforces - 2278D

// 1. We need to make all elements equal using increasing and decreasing
//    operations, while minimizing the total cost and number of operations.

// 2. Initially, consider the effect of choosing a final common value X.
//    Each element needs to compensate for its difference from X.

// 3. An element can be locked during both increasing and decreasing
//    operations. Therefore, we should not force elements into only one
//    process. Its minimum locking cost depends on |a[i] - X|.

// 4. Now the problem becomes finding X that minimizes:
//       sum of |a[i] - X|
//
//    This is a standard optimization problem: the sum of absolute
//    differences is minimized at the median.

// 5. So, sort the array and choose its median as the final common value.

// 6. Next, minimize the number of operations.
//    Multiple elements can be locked in the same operation, so we
//    don't need to add the individual requirements.
//    We only need enough increasing operations for the maximum element
//    and enough decreasing operations for the minimum element.

// 7. Therefore:
//       increasing operations = max - median
//       decreasing operations = median - min
//
//    Total operations = max - min

// Final:
//    minCost = sum of |a[i] - median|
//    minOps  = max - min
//
// Time Complexity: O(n log n)

package greedy;
import java.util.Arrays;
import java.util.Scanner;

public class DLockAndUnlock {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i=0; i<n; i++) a[i] = sc.nextLong();

            Arrays.sort(a);

            long median = a[n/2];

            long ops = 0;
            long cost = 0;
            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;
            
            for (int i=0; i<n; i++){

                cost += Math.abs(a[i] - median);
                max = Math.max(max, a[i]);
                min = Math.min(min, a[i]);
            }

            ops = max - min;

            System.out.println(cost + " " + ops);
        }

        sc.close();
    }
}