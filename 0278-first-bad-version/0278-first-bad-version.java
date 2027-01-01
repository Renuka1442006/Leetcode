
public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int low = 1;
        int high = n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                // Mid is bad.
                // First bad version can be mid or before it.
                high = mid;
            } 
            else {
                // Mid is good.
                // First bad version must be after mid.
                low = mid + 1;
            }
        }

        return low;
    }
}
