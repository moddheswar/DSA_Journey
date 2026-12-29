import java.util.*;

public class AQuietHourAlarm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int a = sc.nextInt();
            int d = sc.nextInt();
            int l = sc.nextInt();
            int r = sc.nextInt();
            int k = sc.nextInt();
            if(a>=l && a<=r){
                    a=r+1;
            }
            while(k-->1){
                a+=d;
                if(a>=l && a<=r){
                    a=r+1;
                }
            }
            System.out.println(a);
        }
        sc.close();
    }
}