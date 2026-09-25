import java.util.*;

public class Appender{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        if(s.charAt(s.length() - 1) == 'e'){
            System.out.println(s+"r");
        }
        else{
            System.out.println(s+"er");
        }
        sc.close();
    }
}