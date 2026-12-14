import java.util.HashMap;
import java.util.Scanner;

public class CSuitablePairs {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i=0; i<n; i++) a[i] = sc.nextInt();

            HashMap<Integer, Integer> lastSeen = new HashMap<>();
            int l = 0;
            int r = 0;
            int count = 0;

            while (r < n){

                if (lastSeen.getOrDefault(a[r], -1) >= l){

                    if (lastSeen.get(a[r]) > l && a[l] == a[r]) count += 2;
                    else count += 1;

                    l = lastSeen.get(a[r]);
                }

                lastSeen.put(a[r], r);
                r ++;
            }

            System.out.println(count);
        }

        sc.close();
    }
}