import java.util.*;

public class BeltSCanBadge{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] gr = new char[2][];
        int[][] dp = new int[2][n+1];
        gr[0] = sc.next().toCharArray();
        gr[1] = sc.next().toCharArray();
        for(int i=1;i<=n;i++){
            for(int x = 0;x<2;x++){
                if(gr[x][i-1] == '.'){
                    dp[x][i] = Math.max(dp[Math.abs(x)][i-1],dp[Math.abs(x-1)][i-1] + 1);
                }
                else{
                    dp[x][i] = Math.max(dp[Math.abs(x)][i-1],dp[Math.abs(x-1)][i-1] );
                }
            }
        }
        System.out.println(Math.max(dp[0][n],dp[1][n]));
        sc.close();
    }
}