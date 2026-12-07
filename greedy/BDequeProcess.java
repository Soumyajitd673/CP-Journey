// codeforces - 2128B

package greedy;
import java.util.Scanner;

public class BDequeProcess {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] p = new int[n];
            for (int i=0; i<n; i++) p[i] = sc.nextInt();

            int l = 0;
            int r = n - 1;
            int parity = 1;
            StringBuilder sb = new StringBuilder();

            while (l < r) {

                if (p[l] > p[r]){

                    if (parity == 1){
                        sb.append('R');
                        sb.append('L');
                    }
                    else{
                        sb.append('L');
                        sb.append('R');
                    }
                }
                else{

                    if (parity == 1){
                        sb.append('L');
                        sb.append('R');
                    }
                    else{
                        sb.append('R');
                        sb.append('L');
                    }
                }

                parity *= -1;
                l ++;
                r --;
            }

            if (n % 2 != 0){
                sb.append('L');
            }

            System.out.println(sb.toString());
        }

        sc.close();
    }
}