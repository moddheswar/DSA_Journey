import java.util.*;

public class ABlueCandiesOnly{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            String str = sc.next();
            int max = 0;
            int i = 0;
            while(i<n){
                int c = 0;
                
                if(str.charAt(i) == 'B'){
                    max++;
                    i++;
                }
                while(i<n && str.charAt(i) == 'R'){
                    c++;
                    i++;
                }
                max += c/2;
            }
            System.out.println(max);
        }
        sc.close();
    }
}