import java.util.*;

public class AMooLanguageSchool{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int K = sc.nextInt();
            int N = sc.nextInt();
            String S = sc.next();
            int count = 0;
            for(int i = 0;i<K;){
                int c = 1;
                for(int j=0;j<N && i<K;j++,i++){
                    if(S.charAt(i) ==  '0'){
                        c =0;
                    }
                }
                count += c;
            }
            System.out.println(count);
        }
        sc.close();
    }
}