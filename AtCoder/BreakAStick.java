import java.util.*;

public class BreakAStick{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int sum = 0;
        for(int i=0;i<N;i++){
            sum += sc.nextInt();
            arr[i] = sum;
        }
        int min = Integer.MAX_VALUE;
        for(int i=0;i<N - 1;i++){
            min = Math.min(min,Math.abs(arr[i]  - (arr[N -1] - arr[i])));
        }
        System.out.println(min);
        sc.close();
    }
}