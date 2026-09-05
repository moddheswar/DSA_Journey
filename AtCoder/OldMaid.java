import java.util.*;

public class OldMaid{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Set<Integer> set = new HashSet<>();
        long sum = 0;
        for(int i=0;i<N;i++){
            int temp = sc.nextInt();
            if(set.contains(temp)){
                set.remove(temp);
                sum -= temp;
                
            }
            else{
                sum += temp;
                set.add(temp);
            }
        }
        System.out.println(sum);
        sc.close();
    }
}