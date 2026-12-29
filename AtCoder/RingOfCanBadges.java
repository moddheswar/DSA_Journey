import java.util.*;

public class RingOfCanBadges{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            b[i] = sc.nextInt();
        }
        int[] rot = new int[n];
        int max = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(a[i] == b[(i +j) % n]){
                    rot[j] ++;
                }
            }
        }
        for(int i=0;i<n;i++){
            max = Math.max(rot[i],max);
        }
        System.out.println(max);
        sc.close();
    }
}