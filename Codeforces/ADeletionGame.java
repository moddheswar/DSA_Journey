import java.util.*;

public class ADeletionGame{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            Set<Integer> set = new HashSet<>();
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
                set.add(arr[i]);
            }
            int res = 0;
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(set.contains(arr[i]+arr[j])){
                        res++;
                        set.remove(arr[i]+arr[j]);
                    }
                }
            }
            System.out.println(res);

        }
        sc.close();
    }
}