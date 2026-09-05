import java.util.*;

public class CoefficientStair {

    static void dfs(int N, int remaining, int position,
                    int[] arr, List<int[]> res) {

        // Last position: calculate directly
        if (position == N) {
            if (remaining % N == 0) {
                arr[position - 1] = remaining / N;
                res.add(arr.clone());
            }
            return;
        }

        // Ai can be at most remaining / position
        int max = remaining / position;

        for (int x = 0; x <= max; x++) {
            arr[position - 1] = x;

            dfs(
                N,
                remaining - position * x,
                position + 1,
                arr,
                res
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        List<int[]> res = new ArrayList<>();
        int[] arr = new int[N];

        dfs(N, K, 1, arr, res);

        StringBuilder out = new StringBuilder();

        for (int[] sequence : res) {
            for (int x : sequence) {
                out.append(x).append(' ');
            }
            out.append('\n');
        }

        System.out.print(out);

        sc.close();
    }
}