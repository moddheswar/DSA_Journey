import java.util.*;

public class SwapToGather2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = sc.next();
        int[] pre = new int[n+1];
        int sum = 0;
        for(int i=0;i<n;i++){
            if(str.charAt(i) == '1'){
                sum++;
            }
            pre[i+1] = sum;
        }
        int max = Integer.MAX_VALUE;
        for(int i=sum;i<=n;i++){
            max = Math.min(pre[n]-pre[i] + pre[i - sum],max);
        }
        System.out.println(max==Integer.MAX_VALUE ? 0 : max);
        sc.close();
    }
}