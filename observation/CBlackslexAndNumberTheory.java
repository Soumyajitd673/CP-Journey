// codeforces - 2179C

// core idea -> The indentical number which the final array contains ranges between [0, min(a_i)]
// for 0, we take the x_i = a_i so a_i % x_i = 0, implies k = min(a_i)
// for min(a_i), we do not mod the min at all and for all other elements x_i = a_i - min(a_i)
// so for this case k = (2nd smallest) - min(a_i)
// for any number in between x_i < min(a_i) where k in less than the 0 case.


package observation;
import java.util.Scanner;

public class CBlackslexAndNumberTheory {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i=0; i<n; i++) arr[i] = sc.nextInt();

            int min = Integer.MAX_VALUE;

            for (int a : arr){
                min = Math.min(a, min);
            }

            int min2 = Integer.MAX_VALUE;

            for (int a : arr){
                if (a == min) continue;
                min2 = Math.min(a, min2);
            }

            int res = Math.max(min, min2 - min);

            System.out.println(res);
        }

        sc.close();
    }
}