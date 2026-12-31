import java.util.*;

public class BEatingContest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            if(x == n || y == m || x ==1 || y == 1){
                System.out.println("Alice");
            }
            else if(((n*m) - 5 )%2 == 0){
                System.out.println("Bob");
            }
            else{
                System.out.println("Alice");
            }
        }
        sc.close();
    }
}