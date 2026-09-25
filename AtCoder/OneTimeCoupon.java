import java.util.*;
public class OneTimeCoupon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int N = sc.nextInt();
            long[][] itm = new long[N][3];
            long total = 0;
            long minA = Long.MAX_VALUE;
            for (int i = 0; i < N; i++) {
                long A = sc.nextLong();
                long B = sc.nextLong();
                itm[i][0] = A - B;
                itm[i][1] = A;
                itm[i][2] = B;
                total += A;
                minA = Math.min(minA, A);
            }
            Arrays.sort(itm, (a, b) -> Long.compare(b[0], a[0]));
            long ans = total;
            long savings = 0;
            for (int k = 1; k <= N; k++) {
                savings += itm[k - 1][0];
                long extra = Math.max(0L, 2L * k - N);
                long cur = total - savings + extra * minA;
                ans = Math.min(ans, cur);
            }
            System.out.println(ans);
        }
        sc.close();
    }
}