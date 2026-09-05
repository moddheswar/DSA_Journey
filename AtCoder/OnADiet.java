import java.util.*;

public class OnADiet{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        long K = sc.nextLong();
        long sum = 0;
        long[] dp = new long[N + M +1];
        for(int i=M ;i<N+M;i++){
            sum -= dp[i - M ];
            long inp = sc.nextLong();
            if(sum + inp <= K){
                sum += inp;
                dp[i] = inp;
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }

        sc.close();
    }
}