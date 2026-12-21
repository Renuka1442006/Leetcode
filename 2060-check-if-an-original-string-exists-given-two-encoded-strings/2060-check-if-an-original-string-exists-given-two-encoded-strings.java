
class Solution {

    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        // diff range: -1000 to 1000
        dp = new Boolean[n + 1][m + 1][2001];

        return solve(s1, s2, 0, 0, 0);
    }

    boolean solve(String s1, String s2,
                  int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int d = diff + 1000;

        if (dp[i][j][d] != null) {
            return dp[i][j][d];
        }

        boolean ans = false;

        // Case 1: Read a number from s1
        if (i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j,
                          diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Case 2: Read a number from s2
        if (!ans && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1,
                          diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Case 3: s1 has extra unmatched characters
        else if (diff > 0) {

            if (j < s2.length() &&
                Character.isLetter(s2.charAt(j))) {

                ans = solve(s1, s2, i, j + 1,
                            diff - 1);
            }
        }

        // Case 4: s2 has extra unmatched characters
        if (!ans && diff < 0) {

            if (i < s1.length() &&
                Character.isLetter(s1.charAt(i))) {

                ans = solve(s1, s2, i + 1, j,
                            diff + 1);
            }
        }

        // Case 5: Both current characters are letters
        if (!ans && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            ans = solve(s1, s2, i + 1, j + 1, 0);
        }

        dp[i][j][d] = ans;

        return ans;
    }
}
