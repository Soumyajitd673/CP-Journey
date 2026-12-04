// codeforces - 2034B


package greedy;

import java.util.Scanner;

public class BRakhshSRevival {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            String str = sc.next();

            int ops = 0;
            int count = 0;
            int i = 0;

            while (i < n){

                if (str.charAt(i) == '0') count ++;
                else{

                    ops += count / (m + k - 1);
                    int rem = count % (m + k - 1);

                    if (rem >= m){
                        ops ++;
                        i += m - 1 + k - rem - 1;
                    }

                    count = 0;
                }

                i ++;
            }

            ops += count / (m + k - 1);
            int rem = count % (m + k - 1);

            if (rem >= m) ops ++;

            System.out.println(ops);
        }

        sc.close();
    }
}