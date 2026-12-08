import java.util.*;

public class CMinimalString{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        StringBuilder sb = new StringBuilder();
        int n = str.length();
        char[] min = new char[n];
        min[n-1] = str.charAt(n-1);
        for(int i=n-2;i>=0;i--){
            min[i] = (char) Math.min(min[i+1],str.charAt(i));
        }
        Stack<Character> stk = new Stack<>();
        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && stk.peek() <= min[i]){
                sb.append(stk.pop());
            }
            if(str.charAt(i) == min[i]){
                sb.append(str.charAt(i));
            }
            else{
                stk.push(str.charAt(i));
            }
        }
        while(!stk.isEmpty()){
            sb.append(stk.pop());
        }
        System.out.println(sb);
        sc.close();
    }
}