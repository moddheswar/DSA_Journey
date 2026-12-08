import java.util.*;

public class BFashionableArray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int t =sc.nextInt();
        while (t-- > 0) {
            int n =sc.nextInt();
            Set<Integer> set =new HashSet<>();
            HashMap<Integer, Integer> map= new HashMap<>();
            for (int i = 0; i < n; i++) {
                int x =sc.nextInt();
                set.add(x);
                map.put(x,map.getOrDefault(x, 0)+1);
            }
            List<Integer> list =new ArrayList<>(set);
            Collections.sort(list, Collections.reverseOrder());
            for (int x : list) {
                int count =map.get(x);
                while (count > 0) {
                    System.out.print(x+" ");
                    count--;
                }
            }
            System.out.println();
        }
        sc.close();
    }
}