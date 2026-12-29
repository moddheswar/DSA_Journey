import java.util.*;

public class AInsertANumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] arr = new int[n];
            int max = x;
            for(int i=0;i<n;i++){
                
                max = Math.max(max,sc.nextInt());
                arr[i] = max;
                
            }
            int[] sum = new int[n];
            for(int i=0;i<n;i++){
                if(i==0){
                    sum[i] = arr[i] * 2;
                }
                else{
                    sum[i] = sum[i-1] + arr[i];
                }
                System.out.print(sum[i]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}