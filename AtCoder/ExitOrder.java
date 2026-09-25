import java.util.*;

public class ExitOrder{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int st = 0;
        int ed = 10;
        boolean flage = true;
        for(int i=1;i<=N;i++){
            int cur = sc.nextInt();
            if(!(cur >= st && cur <= ed)){
                flage = false;
            }
            if(i % 10 == 0){
                st+=10;
                ed+=10;
            }
        }
        if(flage) System.out.println("Yes");
        else System.out.println("No");
        sc.close();
    }
}