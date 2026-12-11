// codeforces - 1324C

package observation;
import java.util.Scanner;

public class CFrogJumps {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            String s = sc.next();

            int len = 0;
            int maxLen = len;

            for (int i=0; i<s.length(); i++){

                if (s.charAt(i) == 'L'){
                    len ++;
                }
                else{
                    maxLen = Math.max(maxLen, len);
                    len = 0;
                }
            }

            maxLen = Math.max(maxLen, len);

            System.out.println(maxLen + 1);
        }

        sc.close();
    }
}