// codeforces - 2096B

package greedy;
import java.util.PriorityQueue;
import java.util.Scanner;

public class BWonderfulGloves {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int k = sc.nextInt();
            long[] l = new long[n];
            long[] r = new long[n];
            for (int i=0; i<n; i++) l[i] = sc.nextLong();
            for (int i=0; i<n; i++) r[i] = sc.nextLong();

            long total = 0;
            PriorityQueue<Long> pq = new PriorityQueue<>();

            for (int i=0; i<n; i++){

                if (l[i] > r[i]){
                    total += l[i];
                    pq.offer(r[i]);
                }
                else{
                    total += r[i];
                    pq.offer(l[i]);
                }

                if (pq.size() >= k){
                    pq.poll();
                }
            }

            while (! pq.isEmpty()) {
                total += pq.poll();
            }

            System.out.println(total + 1);
        }

        sc.close();
    }
}