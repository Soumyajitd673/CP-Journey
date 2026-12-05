// codeforces - 1251A

package implementation;
import java.util.Scanner;

public class ABrokenKeyboard {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            String key = sc.next();

            boolean[] correct = new boolean[26];

            int count = 1;

            for (int i=1; i<key.length(); i++){

                if (key.charAt(i) == key.charAt(i-1)) count ++;
                else{

                    if (count % 2 == 1){
                        char ch = key.charAt(i-1);
                        correct[ch - 'a'] = true;
                    }

                    count = 1;
                }
            }

            if (count % 2 == 1){
                char ch = key.charAt(key.length() - 1);
                correct[ch - 'a'] = true;
            }

            StringBuilder sb = new StringBuilder();

            for (int i=0; i<26; i++){

                if (correct[i]){
                    sb.append( (char) (i + (int) 'a'));
                }
            }

            System.out.println(sb.toString());
        }

        sc.close();
    }
}