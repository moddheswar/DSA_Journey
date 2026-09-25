import java.util.*;

public class AMonocarpSContest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int f = sc.nextInt();
            int z = 0;
            for(int i=0;i<n-2;i++){
                if(sc.nextInt()==0){
                    z++;
                }
            }
            int l = sc.nextInt();
            if(l == 0 && f == 0){
                System.out.println(0);
            }
            else if(l == 1 && f == 1){
                if(z >= 2)System.out.println(2);
                else System.out.println(-1);
            }
            else if(z >=1){
                System.out.println(1);
            }
            else{
                System.out.println(-1);
            }
        
        }
        sc.close();
    }
}