import java.util.*;

public class Automat{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        long K = sc.nextLong();
        long X = sc.nextLong();
        long Y = sc.nextLong();
        K *= Y;
        long[] ds = new long[N];
        long[] dk = new long[M + 1];
        dk[M] = Integer.MAX_VALUE;
        for(int i=0;i<N;i++){
            ds[i] = sc.nextLong();
        }
        for(int i=0;i<M;i++){
            dk[i] = sc.nextLong();
        }
        Arrays.sort(ds);
        Arrays.sort(dk);
        long sum = 0;
        for(int i=0;i<N;i++){
            sum += ds[i];
            ds[i] = sum;
        }
        sum =0;
        int max = 0;
        for(int i=0;i<=M;i++){
            sum += dk[i];
            dk[i] = sum;
            if(dk[i] > K && max == 0){
                max = i + 1;
            }
        }
        long res = 0;
        long pro;
        for(int i=0;i<max;i++){
            long rem_k = K - dk[i];
            pro = i + 1;
            int ptr = 0;
            while(ds[ptr] < rem_k){
                ptr++;
            }
            pro += ptr;
            res = Math.max(pro,res);
        }
        System.out.println(res);
        sc.close();
    }
}