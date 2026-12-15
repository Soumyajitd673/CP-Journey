package contests.Div2_15_dec_26;
import java.util.HashMap;
import java.util.Scanner;

public class BCutByGcd {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (a == b){
                System.out.println(-1);
                continue;
            }

            HashMap<Integer, Integer> primeA = primeFactors(a);
            HashMap<Integer, Integer> primeB = primeFactors(b);

            //System.out.println(primeA.toString());
            //System.out.println(primeB.toString());

            int min = Integer.MAX_VALUE;

            for (int p : primeA.keySet()){

                if (primeB.containsKey(p) ){

                    if (primeA.get(p) == primeB.get(p)) continue;

                    double base = (double) p;
                    double power = (double) Math.min(primeA.get(p), primeB.get(p)) + 1;

                    min = Math.min(min, (int) Math.pow(base, power));
                }
                else{
                    min = Math.min(min, p);
                }
            }

            for (int p : primeB.keySet()){

                if (primeA.containsKey(p)){

                    if (primeA.get(p) == primeB.get(p)) continue;

                    double base = (double) p;
                    double power = (double) Math.min(primeA.get(p), primeB.get(p)) + 1;

                    min = Math.min(min, (int) Math.pow(base, power));
                }
                else{
                    min = Math.min(min, p);
                }
            }

            System.out.println(min);
        }

        sc.close();
    }

    private static HashMap<Integer, Integer> primeFactors(int num){

        HashMap<Integer, Integer> fac = new HashMap<>();

        for (int d = 2; d <= num / d; d++) {

            while (num % d == 0) {
                num /= d;
                fac.put(d, fac.getOrDefault(d, 0) + 1);
            }
        }

        if (num > 1) {
            fac.put(num, 1);
        }

        return fac;
    }
}