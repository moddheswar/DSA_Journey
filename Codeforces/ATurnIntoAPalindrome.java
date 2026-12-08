import java.util.*;

public class ATurnIntoAPalindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            char ch = sc.next().charAt(0);
            String str = sc.next();
            int count = 0;
            for(int i=0;i<n/2;i++){
                if(str.charAt(i) != str.charAt(n - 1 - i)){
                    if((str.charAt(i) == ch || str.charAt( n - 1 - i) == ch)){
                        count++;
                    }
                    else{
                        count+=2;
                    }
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}