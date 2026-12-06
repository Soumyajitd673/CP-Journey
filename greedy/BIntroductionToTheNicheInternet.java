// codeforces - 2284B

// core idea -> when all items are put in accending order we get all pleasant donations.
// when all items are put in decending order we get only one pleasant donation at 1st place.
// for k pleasant donations [ [k largest donations in accending order], [other n-k donations in decending order]]
// edge case -> when there are multiple max elements then getting exactly k donation might not be possible


package greedy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BIntroductionToTheNicheInternet {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] donation = new int[n];
            for (int i=0; i<n; i++) donation[i] = sc.nextInt();

            Arrays.sort(donation);

            ArrayList<Integer> order = new ArrayList<>();

            for (int i=n-k; i<n; i++){
                order.add(donation[i]);
            }

            for (int i=n-k-1; i>=0; i--){
                order.add(donation[i]);
            }

            int count = 1;
            long sum = order.get(0);

            for (int i=1; i<n; i++){

                if ((long) order.get(i) * i >= sum){
                    count ++;
                }

                sum += order.get(i);
            }

            if (count == k){
                System.out.println("YES");

                for (int i=0; i<n; i++){
                    System.out.print(order.get(i) + " ");
                }

                System.out.println();
            }
            else{
                System.out.println("NO");
            }
        }

        sc.close();
    }
}