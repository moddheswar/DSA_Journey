import java.util.*;

public class AlphameticPrime{
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    static boolean condition(String str,int n){
        Map<Character,Integer> mapa = new HashMap<>();
        Map<Integer,Character> mapb = new HashMap<>();
        for(int i=str.length() - 1;i>=0;i--){
            if((!mapa.containsKey(str.charAt(i)) && !mapb.containsKey(n%10))  || (mapa.containsKey(str.charAt(i)) && mapb.containsKey(n%10) && mapa.get(str.charAt(i)) ==n%10 && mapb.get(n%10) ==str.charAt(i))){
                mapa.put(str.charAt(i),n%10);
                mapb.put(n%10,str.charAt(i));
                n/=10;
            }
            else{
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int n = str.length();
        if(n == 1){
            System.out.println(2);
        }
        else{
            int st = (int) Math.pow(10,n - 1)+1;
            int ed = (st * 10) - 1;
            for(;st<=ed;st+=2){
                if(isPrime(st)){
                    if(condition(str,st)){
                        System.out.println(st);
                        return;
                    }
                }
            }
            System.out.println(-1);
        }
        sc.close();
    }
}