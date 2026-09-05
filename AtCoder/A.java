import java.util.*;

public class A {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.next().replaceAll("[^A]", "."));
        System.out.println(sb);
        sc.close();
    }
}
