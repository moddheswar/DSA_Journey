
import java.util.*;
public class Codevita1{
    static int W,H,N,K,C;
    static int[] L,B;
    static boolean[] R;
    static boolean[][] ob;

    static boolean solve(int k){
        if(k==N) return true;
        for(int r=0;r<=(R[k]?1:0);r++){
            int l=(r==0)?L[k]:B[k];
            int b=(r==0)?B[k]:L[k];
            for(int i=C;i<=H-l-C;i++){
                for(int j=C;j<=W-b-C;j++){
                    boolean valid=true;
                    for(int x=i-C;x<i+l+C;x++){
                        for(int y=j-C;y<j+b+C;y++){
                            if(ob[x][y]){
                                valid=false;
                                break;
                            }
                        }
                        if(!valid) break;
                    }
                    if(!valid) continue;
                    for(int x=i-C;x<i+l+C;x++){
                        for(int y=j-C;y<j+b+C;y++){
                            ob[x][y]=true;
                        }
                    }
                    if(solve(k+1)) return true;
                    for(int x=i-C;x<i+l+C;x++){
                        for(int y=j-C;y<j+b+C;y++){
                            ob[x][y]=false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        W=sc.nextInt();
        H=sc.nextInt();
        N=sc.nextInt();
        K=sc.nextInt();
        C=sc.nextInt();
        L=new int[N];
        B=new int[N];
        R=new boolean[N];
        for(int i=0;i<N;i++){
            L[i]=sc.nextInt();
            B[i]=sc.nextInt();
            R[i]=sc.nextInt()!=0;
        }
        ob=new boolean[H][W];
        for(int i=0;i<K;i++){
            int x=sc.nextInt();
            int y=sc.nextInt();
            int n=sc.nextInt();
            for(int j=x-1;j<x-1+n;j++){
                for(int k=y-1;k<y-1+n;k++){
                    ob[j][k]=true;
                }
            }
        }
        System.out.println(solve(0)?"YES":"NO");
        sc.close();
    }
}
