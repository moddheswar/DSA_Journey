import java.util.*;

public class NotX{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(((n + 1)%3)+1);
        sc.close();
    }
}