import java.util.*;

public class Ab{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char[] a = sc.next().toCharArray();
        char[] b = sc.next().toCharArray();
        char[] c = sc.next().toCharArray();
        if(c[0] == a[0] || c[0] == a[1]){
            if(c[1] == b[0] || c[1] == b[1]){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
        else if(c[0] == b[0] || c[0] == b[1]){
            if(c[0] == a[0] || c[0] == a[1]){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
        else{
            System.out.println("No");
        }
        sc.close();
    }
}