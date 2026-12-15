package contests.Div2_15_dec_26;
import java.util.Scanner;

public class AInsertANumber {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] a = new int[n];
            for (int i=0; i<n; i++) a[i] = sc.nextInt();

            
            for (int i=0; i<n; i++){

                long maxVal = 0;

                for (int j=0; j<=i+1; j++){

                    long val = 0;
                    int max = 0;

                    for (int k=0; k<=i+1; k++){

                        int temp = 0;

                        if (k == j){
                            temp = x;
                        }
                        else if (k < j){
                            temp = a[k];
                        }
                        else{
                            temp = a[k-1];
                        }

                        max = Math.max(max, temp);
                        val += max;
                    }

                    maxVal = Math.max(val, maxVal);
                }

                System.out.print(maxVal + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}