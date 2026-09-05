import java.util.*;

public class BomberMad{
    public static int lowerBound(List<Integer> list, int target) {
        if (list == null || list.isEmpty()) return -1;
        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return list.get(left) >= target ? left : list.size() - 1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int K = sc.nextInt();
        char[][] grid = new char[R][C];
        boolean[] rows = new boolean[R];
        boolean[] cols = new boolean[C];
        for(int row = 0;row<R;row++){
            grid[row] = sc.next().toCharArray();
            for(int col = 0;col<C;col++){
                if(grid[row][col] == '#'){
                    rows[row] = true;
                    cols[col] = true;
                }
            }
        }
        List<Integer> srows = new ArrayList<>();
        List<Integer> scols = new ArrayList<>();
        for(int row = 0;row<R;row++){
            if(!rows[row]){
                srows.add(row);
            }
        }
        for(int col = 0;col<C;col++){
            if(!cols[col]){
                scols.add(col);
            }
        }
        
        int count = 0;
        for(int row = 0;row < R;row++){
            for(int col = 0;col < C;col++){
                int steps = 0;
                if(grid[row][col] == '.'){
                    int r = lowerBound(srows,row);
                    steps += Math.min(Math.abs(srows.get(r) - row),Math.abs(srows.get(r > 0 ? r-1 :r) - row));
                    int c = lowerBound(scols,col);
                    steps += Math.min(Math.abs(scols.get(c) - col),Math.abs(scols.get(c > 0 ? c-1 :c) - col));
                    if(steps <= K){
                        count++;
                    }
                }
            }
        }
        System.out.println(count);

        sc.close();
    }
}