package contests.Div3_11_dec_26;
import java.util.Arrays;
import java.util.Scanner;

public class BBananaBoxes {

    static class Pair {
        int val;
        int idx;

        Pair(int val, int idx){
            this.val = val;
            this.idx = idx;
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            Pair[] p = new Pair[n];

            for (int i=0; i<n; i++){
                int val = sc.nextInt();
                p[i] = new Pair(val, i + 1);
            }

            Arrays.sort(p, (a, b) -> Integer.compare(b.val, a.val));

            int curr = 1;
            long dist = 0;

            for (int i=0; i<n; i++){
                dist += (long) Math.abs(p[i].idx - curr);
                curr = p[i].idx;
            }

            System.out.println(dist);
        }

        sc.close();
    }
}