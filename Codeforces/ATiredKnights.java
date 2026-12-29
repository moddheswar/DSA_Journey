import java.util.*;

public class ATiredKnights{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            int[] f = new int[n];
            f[0] = arr[0];
            for(int i=1;i<n;i++){
                f[i] = Math.max(f[i-1],arr[i])-1;
            }
            int[] b = new int[n];
            b[n-1] = arr[n-1];
            for(int i=n-2;i>=0;i--){
                b[i] = Math.max(b[i+1],arr[i])-1;
            }
            int max = 0;
            for(int i=0;i<n-1;i++){
                max = Math.max(Math.max(f[i] , b[i+1])-1,max);
            }
            System.out.println(max);
        }
        sc.close();
    }
}