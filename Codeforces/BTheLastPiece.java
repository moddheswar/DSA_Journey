import java.util.*;

public class BTheLastPiece{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            String str = sc.next();
            int n = str.length();
            if(str.charAt(n-1) == 'L'){
                System.out.println("-1");
                continue;
            }
            long sum = 3;
            for(int i=n-2;i>=0;i--){
                if(str.charAt(i)=='L'){
                    sum++;
                }
                else{
                    sum += sum +1;
                }
            }
            System.out.println(sum);
        }
        sc.close();
    }
}