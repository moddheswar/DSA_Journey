import java.util.*;

public class BFishLoveBottle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long m = sc.nextLong();
            long a = sc.nextLong();
            long c = sc.nextLong();
            long b = sc.nextLong();
            long d = sc.nextLong();

            long kf = n;
            long wz;

            if (kf <= a) {
                wz = 0;
            } else {
                long fish = kf - a - 1;
                long cat = m + a;

                long fishChange = b - a - 1;
                long catChange = a - b - 1;

                if (cat <= b) {
                    wz = 1;
                } else if (fishChange >= 0) {
                    wz = 1;
                } else if (catChange >=0){
                    wz = 0;
                } else {
                    long fishTurns = fish / (-fishChange) ;
                    long catTurns = (cat - b - 1) / (-catChange) ;

                    wz = fishTurns <= catTurns ? 0 : 1;
                }
            }

            System.out.println(wz == 1 ? "Fish" : "Cat");
        }

        sc.close();
    }
}