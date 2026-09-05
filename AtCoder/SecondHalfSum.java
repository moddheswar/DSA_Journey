import java.util.*;

public class SecondHalfSum{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        long sum = 0;
        int N = sc.nextInt();
        for(int i=0;i<N/2;i++){
            sc.nextInt();
        }
        for(int i=N/2;i<N;i++){
            sum += sc.nextInt();
        }
        System.out.println(sum);
        sc.close();
    }
}