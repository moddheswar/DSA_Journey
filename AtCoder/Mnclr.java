import java.util.*;

public class Mnclr{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));
        for(int i=1;i<str.length();i++){
            sb.append('o');
            sb.append(str.charAt(i));
        }
        System.out.println(sb);
        sc.close();
    }
}