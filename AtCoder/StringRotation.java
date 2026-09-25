import java.util.*;

public class StringRotation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        String str2 = sc.next();
        String s = str1+str1;
        System.out.println(s.contains(str2)?"Yes":"No");
        sc.close();
    }
}