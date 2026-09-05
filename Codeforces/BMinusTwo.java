import java.util.*;

public class BMinusTwo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            Map<Integer,Integer> bmp = new HashMap<>();
            Map<Integer,Integer> amp = new HashMap<>();
            int a = Integer.MIN_VALUE;
            int b = Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                int temp = sc.nextInt();
                bmp.put(temp,bmp.getOrDefault(temp,0)+1);
                b = Math.max(bmp.get(temp),b);
                temp = Math.abs(temp - 2);
                amp.put(temp,amp.getOrDefault(temp,0)+1);
                a = Math.max(amp.get(temp),a);
            }
            System.out.println(Math.max(b,a));
        }
        sc.close();
    }
}