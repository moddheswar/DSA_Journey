import java.util.*;

public class AtcoderReverseContest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        StringBuilder sb = new StringBuilder("C");
        int ar = Math.min(X, 50);
        int c = (int)Math.ceil((double)X / 50);
        for(int i=0;i<c;i++){
            sb.insert(0,"C");
        }
        for(int i=0;i<ar;i++){
            sb.insert(0,"AR");
        }
        System.out.println(sb);
        sc.close();
    }
}