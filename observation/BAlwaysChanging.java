// codeforces - 2285A

package observation;
import java.util.Scanner;

public class BAlwaysChanging {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            String s = sc.next();

            int moves = -1;

            // matching with 101010...

            int count1 = 0;
            int count0 = 0;
            char x = '1';

            for (int i=0; i<n; i++){

                if (s.charAt(i) == x){
                    x = (x == '1') ? '0' : '1';
                }
                else{
                    if (s.charAt(i) == '1') count1 ++;
                    else count0 ++;
                }
            }

            int newLen = n - count0 - count1;

            if (newLen > 0 && Math.abs(count0 - count1) <= 1){
                moves = count0 + count1;
            }
            else if (newLen > 1 && count0 > count1 && count0 - count1 <= 2){ // 1010... case
                moves = count0 + count1 + 1;
            }
            else if (newLen > 2 && newLen % 2 == 1 && count0 > count1 && count0 - count1 <= 3){ // 1010...01 case
                moves = count0 + count1 + 2;
            }
            else if (newLen > 1 && newLen % 2 == 0 && count1 > count0 && count1 - count0 <= 2){ // 1010...10 case
                moves = count0 + count1 + 1;
            }



            // matching with 010101...

            count0 = 0;
            count1 = 0;
            x = '0';

            for (int i=0; i<n; i++){

                if (s.charAt(i) == x){
                    x = (x == '1') ? '0' : '1';
                }
                else{
                    if (s.charAt(i) == '1') count1 ++;
                    else count0 ++;
                }
            }

            newLen = n - count0 - count1;

            if (newLen > 0 && Math.abs(count0 - count1) <= 1){
                if (moves == -1) moves = count0 + count1;
                else moves = Math.min(moves, count0 + count1);
            }
            else if (newLen > 1 && count1 > count0 && count1 - count0 <= 2){ // 0101... case
                if (moves == -1) moves = count0 + count1 + 1;
                else moves = Math.min(moves, count0 + count1 + 1);
            }
            else if (newLen > 2 && newLen % 2 == 1 && count1 > count0 && count1 - count0 <= 3){ // 0101...10 case
                if (moves == -1) moves = count0 + count1 + 2;
                else moves = Math.min(moves, count0 + count1 + 2);
            }
            else if (newLen > 1 && newLen % 2 == 0 && count0 > count1 && count0 - count1 <= 2){ // 0101...01 case
                if (moves == -1) moves = count0 + count1 + 1;
                else moves = Math.min(moves, count0 + count1 + 1);
            }

            System.out.println(moves);

        }

        sc.close();
    }
}