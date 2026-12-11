package contests.Div3_11_dec_26;
import java.util.Scanner;

public class AKeysAndLockers {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i=0; i<n; i++) a[i] = sc.nextInt();

            int res = -1;

            for (int i=0; i<n; i++){

                if (a[i] % 3 == 1 || a[i] % 3 == 0){

                    if (res == -1) res = a[i];
                    else res = Math.min(res, a[i]);
                }
            }

            System.out.println(res);
        }

        sc.close();
    }
}