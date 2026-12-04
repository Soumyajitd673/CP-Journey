// codeforces - 1760D


package implementation;
import java.util.Scanner;

public class DChallengingValleys {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i=0; i<n; i++) arr[i] = sc.nextInt();

            if (n == 1){
                System.out.println("YES");
                continue;
            }

            int l = 0;
            int r = 0;
            int count = 0;

            while (r < n) {
                
                if (arr[l] == arr[r]){
                    r ++;
                }
                else{

                    if ((l == 0 || arr[l-1] > arr[l]) && arr[r] > arr[r-1]){
                        count ++;
                    }

                    l = r;

                    if (count > 1) break;
                }
            }

            if (l == 0 || arr[l-1] > arr[l]){
                count ++;
            }
            

            if (count == 1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }

        sc.close();

    }
}