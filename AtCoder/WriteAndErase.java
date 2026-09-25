import java.util.*;

public class WriteAndErase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            int temp = sc.nextInt();
            if(set.contains(temp)){
                set.remove(temp);
                continue;
            }
            set.add(temp);
        }
        System.out.println(set.size());
        sc.close();
    }
}