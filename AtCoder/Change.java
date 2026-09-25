import java.util.*;

public class Change{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[3];
        for(int k=0;k<n;k++){
            int x = sc.nextInt();
            x %= 1000;
            x = 1000 - x;
            for(int i=0;i<3;i++){
                arr[i] += (x/Math.pow(10,i)) % 10;
            }
        }
        System.out.println(arr[0] +" "+arr[1] +" " + arr[2]);
        sc.close();
    }
}