import java.util.Scanner;

public class AStickyKey {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            String s = sc.next();

            int res = 0;
            int count = 1;

            for (int i=1; i<n+1; i++){

                if (s.charAt(i) == s.charAt(i-1)){
                    count ++;
                }
                else{
                    if (count >= 2){
                        res ++;
                    }
                    count = 1;
                }
            }

            if (count >= 2){
                res ++;
            }

            System.out.println(res);
        }

        sc.close();
    }
}