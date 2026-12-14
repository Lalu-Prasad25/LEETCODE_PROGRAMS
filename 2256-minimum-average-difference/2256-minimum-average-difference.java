class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefixSum[] = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        long ad = 0;
        long mad = Long.MAX_VALUE;
        int madIdx = -1;
        long prefixAvg = 0, suffixAvg = 0;
        for(int i=0;i<n-1;i++) {
            prefixAvg = prefixSum[i]/(i+1);
            suffixAvg = (prefixSum[n-1]-prefixSum[i])/(n-1-i);

            ad = Math.abs(prefixAvg - suffixAvg);
            if(ad < mad) {
                mad = ad;
                madIdx = i;
            }
        }
        prefixAvg = prefixSum[n-1]/n;
        ad = prefixAvg;
        if(ad < mad) {
            mad = ad;
            madIdx = n-1;
        }
        return madIdx;
    }
}