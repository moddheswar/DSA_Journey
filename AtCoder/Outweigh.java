import java.util.*;

public class Outweigh{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n];
        long[] b = new long[n];
        long am = 0;
        long bm = 0;
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            b[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(a[i]>b[i]){
                am += a[i] - b[i];
            }
            else{
                bm += b[i] - a[i];
            }
        }
        if(am == 0){
            System.out.println("No");
        }
        
        else{
            long m = (bm/am) + 2;
            System.out.println("Yes");
            for(int i=0;i<n;i++){
                if(a[i] <= b[i]){
                    System.out.print(1 + " ");
                }
                else{
                    System.out.print(m+ " ");
                }
            }

        }
        sc.close();
    }
}