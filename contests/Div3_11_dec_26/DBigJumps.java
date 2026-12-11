package contests.Div3_11_dec_26;
import java.util.Scanner;

public class DBigJumps {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            String s = sc.next();

            
            long pts = 1;
            char lastMove = s.charAt(0);
            long res = 0;

            for (int i=1; i<n; i++){

                char ch = s.charAt(i);

                if (ch == 'R' || ch == 'L'){

                    if (lastMove == 'U' || lastMove == 'D'){
                        pts = 1;
                    }
                    else if (lastMove == ch){
                        pts ++;
                    }
                    else{
                        res += pts;
                        pts ++;
                    }
                }
                else{ // ch = 'U' or 'D'

                    if (lastMove == 'R' || lastMove == 'L'){
                        pts = 1;
                    }
                    else if (lastMove == ch){
                        pts ++;
                    }
                    else{
                        res += pts;
                        pts ++;
                    }
                }

                lastMove = ch;
            }

            System.out.println(res);
            
        }

        sc.close();
    }
}