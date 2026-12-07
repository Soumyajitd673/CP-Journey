// codeforces - 2208B

package implementation;
import java.util.PriorityQueue;
import java.util.Scanner;

public class BCyclists {

    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int k = sc.nextInt();
            int p = sc.nextInt();
            int m = sc.nextInt();

            int[] arr = new int[n];
            for (int i=0; i<n; i++) arr[i] = sc.nextInt();

            int count = 0;

            if (p <= k){

                if (m < arr[p-1]){
                    System.out.println(count);
                    continue;
                }

                count ++;
                m -= arr[p-1];
            }
            else{

                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
                int sum = 0;

                for (int i=0; i<p-1; i++){

                    pq.offer(arr[i]);
                    sum += arr[i];

                    if (pq.size() > p - k){
                        sum -= pq.poll();
                    }
                }

                sum += arr[p-1];

                if (m < sum){
                    System.out.println(count);
                    continue;
                }

                count ++;
                m -= sum;
            }

            PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

            int sum = 0;

            for (int i=0; i<n; i++){

                if (i == p - 1) continue;
                pq.offer(arr[i]);
                sum += arr[i];

                if (pq.size() > n - k){
                    sum -= pq.poll();
                }
            }

            sum += arr[p-1];

            count += m / sum;

            System.out.println(count);      
        }

        sc.close();
    }
}