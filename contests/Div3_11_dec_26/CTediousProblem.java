package contests.Div3_11_dec_26;
import java.util.Scanner;

public class CTediousProblem {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int x = sc.nextInt();
            long[] arr = new long[n];
            for (int i=0; i<n; i++) arr[i] = sc.nextLong();

            boolean possible = true;
            StringBuilder sb = new StringBuilder();
            sb.append('-');

            for (int i=1; i<n; i++){

                if (arr[i] >= arr[i-1]){
                    sb.append('-');
                }
                else{

                    long plus = arr[i] + x;
                    long mul = arr[i] * x;

                    if (plus <= mul){

                        if (plus >= arr[i-1]){
                            arr[i] = plus;
                            sb.append('+');
                        }
                        else if (mul >= arr[i-1]){
                            arr[i] = mul;
                            sb.append('*');
                        }
                        else{
                            possible = false;
                            break;
                        }
                    }
                    else{

                        if (mul >= arr[i-1]){
                            arr[i] = mul;
                            sb.append('*');
                        }
                        else if (plus >= arr[i-1]){
                            arr[i] = plus;
                            sb.append('+');
                        }
                        else{
                            possible = false;
                            break;
                        }

                    }
                } 
            }

            if (possible){
                System.out.println(sb.toString());
            }
            else{
                System.out.println(-1);
            }
        }

        sc.close();
    }
}