import java.util.*;

public class AMinMaxGame{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int oc = 0;
            int zc = 0;
            for(int i=0;i<n;i++){
                if(sc.nextInt() == 1){
                    oc++;
                }
                else{
                    zc++;
                }
            }
            if(zc > oc){
                System.out.println("Elsie");
            }
            else{
                System.out.println("Bessie");
            }
        }
        sc.close();
    }
}