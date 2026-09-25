import java.util.*;

public class ThirdLargestNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int f = Integer.MIN_VALUE;
        int s = Integer.MIN_VALUE;
        int t = Integer.MIN_VALUE;
        for(int i=1;i<=N;i++){
            int x = sc.nextInt();
            if(x>f){
                t = s;
                s = f;
                f = x;
            }
            else if(x>s){
                t = s;
                s = x;
            }
            else if(x>t){
                t = x;
            }
            if(i>=3){
                System.out.println(t);
            }
        }
    }
}