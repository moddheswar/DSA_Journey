import java.util.*;

public class WildCard{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String S = sc.next();
        String T = sc.next();
        
        for(int i=0;i<n;i++){
            if(T.charAt(i) != '*' && (S.charAt(i) != T.charAt(i))){
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");
        sc.close();
    }
}