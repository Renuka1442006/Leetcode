class Solution {
    public int maxAbsoluteSum(int[] nums) {
       int minsum=0;
       int maxsum=0;
       int minans=0;
       int maxans=0;
       int n=nums.length;
       for(int i=0;i<n;i++)
       {
            minsum=Math.min(0,minsum+nums[i]);
            maxsum=Math.max(0,maxsum+nums[i]);
            minans=Math.min(minsum,minans);
            maxans=Math.max(maxsum,maxans);
       }
       return Math.max(maxans,Math.abs(minans));
    }
}