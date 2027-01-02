import java.util.*;

public class Abstract{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        Set<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for(char ch:str.toCharArray()){
            if(!set.contains(ch)){
                sb.append(ch);
                set.add(ch);
            }
        }
        System.out.println(sb);
        sc.close();
    }
}