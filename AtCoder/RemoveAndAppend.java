import java.util.*;

public class RemoveAndAppend{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Q = sc.nextInt();
        int[] pos = new int[N+1];
        Set<Integer> set = new HashSet<>();
        List<Integer> lst = new ArrayList<>();
        for(int p=1;p<=N;p++){
            int cur = sc.nextInt();
            lst.add(cur);
        }
        for(int q=0;q<Q;q++){
            int cur = sc.nextInt();
            lst.add(cur);
        }
        int[] res = new int[N];
        N--;
        for(int i=lst.size()-1;i>=0;i--){
            if(!set.contains(lst.get(i))){
                res[N] = lst.get(i);
                N--;
            }
            set.add(lst.get(i));
        }
        for(int x:res){
            System.out.print(x+" ");
        }

        sc.close();
    }
}