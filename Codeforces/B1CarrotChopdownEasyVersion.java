import java.util.*;

public class B1CarrotChopdownEasyVersion{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int N = sc.nextInt();
            int M = sc.nextInt();
            int[] cur = new int[M+1];
            for(int i=0;i<N;i++){
                int temp = sc.nextInt();
                cur[temp]++;
            }
            int sum = 0;
            int[] psum = new int[M+1];
            for(int i=1;i<=M;i++){
                psum[i] += cur[i] + sum;
                sum = psum[i];
            }
            int ans = 0;
            for(int i=1;i<=M;i++){
                int carr = psum[M] - psum[i-1];
                if(i*2 <= M){
                    carr += cur[i*2];
                }
                ans = Math.max(ans,carr);
            }
            System.out.println(ans);
        }
        sc.close();
    }
}