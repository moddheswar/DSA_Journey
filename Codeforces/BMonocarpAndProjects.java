import java.util.*;

public class BMonocarpAndProjects{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            long x = sc.nextInt();
            long y = sc.nextInt();
            long k = sc.nextLong();
            long ctr = 0;
            long ans = 0;
            for(int i=0;i<k;i++){
                long rem = (y + ctr) % (x + ctr);
                if(rem == (y - x)){
                    break;
                }
                else{
                    ans += rem;
                    ctr++;
                }
            }
            System.out.println(ans + ((k - ctr) * (y - x)));
        }
        sc.close();
    }
}