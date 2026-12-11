// codeforces - 1847B

// Hint - there is no possible senario where multiple groups have non zero and sum 

package observation;
import java.util.Scanner;

public class BHamonOdyssey {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i=0; i<n; i++) arr[i] = sc.nextInt();

            int groups = 0;
            int andSum = -1;

            for (int i=0; i<n; i++){

                if (andSum == -1){
                    andSum = arr[i];
                    
                }
                else{
                    andSum = andSum & arr[i];
                }

                if (andSum == 0){
                    groups ++;
                    andSum = -1;
                }
            }

            if (groups == 0) groups ++;

            System.out.println(groups);
            
        }

        sc.close();
    }
}
