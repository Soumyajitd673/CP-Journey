package contests.Div3_11_dec_26;
import java.util.Arrays;
import java.util.Scanner;

public class EDivisionPath {

    static class Node {
    
        int x;
        int y;

        Node(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            Node[] nodes = new Node[n];
            for (int i=0; i<n; i++){
                int x = sc.nextInt() - 1;
                int y = sc.nextInt() - 1;
                nodes[i] = new Node(x, y);
            }

            Arrays.sort(nodes, (a, b) -> {
                if (a.x == b.x) return Integer.compare(b.y, a.y);
                return Integer.compare(b.x, a.x);
            });


            int[] temp = new int[n];
            int end = 0;

            for (int i=0; i<n; i++){

                int y = nodes[i].y;

                int l = 0;
                int r = end - 1;

                while (l <= r) {
                    
                    int m = (l + r) / 2;

                    if (temp[m] < y){
                        r = m - 1;
                    }
                    else{
                        l = m + 1;
                    }
                }

                temp[l] = y;

                if (l == end){
                    end ++;
                }
            }
            
            System.out.println(end);
        }

        sc.close();
    }
}