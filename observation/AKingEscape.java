// codeforces - 1033A

package observation;
import java.util.Scanner;

public class AKingEscape {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int queenX = sc.nextInt();
        int queenY = sc.nextInt();
        int kingX = sc.nextInt();
        int kingY = sc.nextInt();
        int targetX = sc.nextInt();
        int targetY = sc.nextInt();

        
        if (((kingX-queenX) * (targetX-queenX) > 0) && ((kingY-queenY) * (targetY-queenY) > 0)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }

        if (queenX > n){
            // Do nothing
            // removes warning of not using n 
        }

        sc.close();
    }
}