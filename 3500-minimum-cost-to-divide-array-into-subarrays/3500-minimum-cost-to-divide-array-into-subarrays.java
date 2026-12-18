
import java.util.*;
import java.math.BigInteger;

class Solution {

    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    boolean isBad(Line a, Line b, Line c) {
        BigInteger left =
            BigInteger.valueOf(b.b - a.b)
            .multiply(BigInteger.valueOf(b.m - c.m));

        BigInteger right =
            BigInteger.valueOf(c.b - b.b)
            .multiply(BigInteger.valueOf(a.m - b.m));

        return left.compareTo(right) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[][] dp = new long[n + 1][n + 1];

        long INF = Long.MAX_VALUE / 4;

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], INF);
        }

        dp[0][0] = 0;

        for (int groups = 1; groups <= n; groups++) {

            Deque<Line> hull = new ArrayDeque<>();

            // First possible previous partition
            int h = groups - 1;

            hull.addLast(new Line(
                -c[h],
                dp[h][groups - 1]
            ));

            for (int i = groups; i <= n; i++) {

                long x = p[i] + (long) k * groups;

                // Remove unnecessary lines
                while (hull.size() >= 2) {

                    Line first = hull.peekFirst();
                    Line second = hull.toArray(new Line[0])[1];

                    if (second.get(x) <= first.get(x)) {
                        hull.removeFirst();
                    } else {
                        break;
                    }
                }

                long best = hull.peekFirst().get(x);

                dp[i][groups] = x * c[i] + best;

                // Add next possible previous partition
                if (i < n && dp[i][groups - 1] != INF) {

                    Line next = new Line(
                        -c[i],
                        dp[i][groups - 1]
                    );

                    while (hull.size() >= 2) {

                        Line last = hull.removeLast();
                        Line secondLast = hull.peekLast();

                        if (isBad(secondLast, last, next)) {
                            continue;
                        }

                        hull.addLast(last);
                        break;
                    }

                    hull.addLast(next);
                }
            }
        }

        long answer = INF;

        for (int groups = 1; groups <= n; groups++) {
            answer = Math.min(answer, dp[n][groups]);
        }

        return answer;
    }
}
