// codeforces - 2234C

// core idea -> to find res[i] 1st traverse clockwise and take the maximum possible water.
// maximum possible water on vessele j is maximum height of pipes which we traversed before.
// this ensures the we take maximum water without overflowing into i th vessele from clockwise side.
// but with this approach it might overflow from c=anticlockwise side.
// so we repeat the process again with anticlockwise direction.
// at each vessele we take minimum of current calculated value and previously calculated value.
// this stops overflow from each side.

// time - O(n^2)  space - O(n)

package two_pointers;
import java.util.Scanner;

public class CVesselsHeightsAndTwoVersionsEasyVersion {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            long[] h = new long[n];
            for (int i=0; i<n; i++) h[i] = sc.nextLong();

            long[] res = new long[n];
            
            for (int i=0; i<n; i++){

                long[] temp = new long[n];
                long max = 0;

                // clockwise traversal
                for (int j=1; j<n; j++){
                    max = Math.max(max, h[(i+j-1) % n]);
                    temp[(i+j) % n] = max;
                }


                max = 0;

                // anticlockwise traversal
                for (int j=1; j<n; j++){
                    max = Math.max(max, h[(n+i-j) % n]);
                    temp[(n+i-j) % n] = Math.min(max, temp[(n+i-j) % n]);
                }


                for (int j=0; j<n; j++){
                    res[i] += temp[j];
                }
            }


            for (int i=0; i<n; i++){
                System.out.print(res[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}