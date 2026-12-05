// codeforces - 1359B


package implementation;
import java.util.Scanner;

public class BNewTheatreSquare {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            String[] square = new String[n];

            for (int i=0; i<n; i++){
                square[i] = sc.next();
            }

            if (2 * x > y){

                int cost = 0;

                for (int r=0; r<n; r++){

                    int count = 0;

                    for (int c=0; c<m; c++){
                        
                        if (square[r].charAt(c) == '.') count ++;
                        else{
                            cost += (count / 2) * y;
                            cost += (count % 2) * x;
                            count = 0;
                        }
                    }

                    cost += (count / 2) * y;
                    cost += (count % 2) * x;
                }

                System.out.println(cost);
            }
            else{

                int count = 0;

                for (int r=0; r<n; r++){

                    for (int c=0; c<m; c++){
                        
                        if (square[r].charAt(c) == '.') count ++;
                    }
                }

                int cost = count * x;

                System.out.println(cost);

            }
        }

        sc.close();
    }
}