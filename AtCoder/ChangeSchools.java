import java.util.*;

public class ChangeSchools{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] arr = new int[K + 1];
        int max = 0;

        for(int i=0;i<N;i++){
            int temp = sc.nextInt();
            arr[temp]++;
            max=Math.max(arr[temp],max);
        }
        int count = 0;
        for(int i=1;i<K+1;i++){
            if(arr[i] + 1 >= max){
                count ++;
            }
        }
        System.out.println(count);
        
        sc.close();
    }
}