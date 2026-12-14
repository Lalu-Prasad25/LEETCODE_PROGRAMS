class Solution {
    public int minimumAverageDifference(int[] nums) {
    
        int n = nums.length;
        if(n == 1){
            return 0;
        }
        long []preSum = new long[n];
        long []sufSum =new long[n];
        preSum[0] = nums[0];
        sufSum[n-1] = nums[n-1]; 
        for(int i = 1;i< n;i++){
            preSum[i] = preSum[i-1]+nums[i];
        }
        for(int i = n-2;i>=0;i--){
            sufSum[i]= sufSum[i+1]+nums[i];
        }
       

        long min = Integer.MAX_VALUE;
        int k=0;
        for(int i=0;i<n;i++){
            long sum1 = preSum[i]/(i+1);
            long sum2=0;
            if (i != n - 1) {
                sum2 = sufSum[i + 1] / (n - i - 1);
            }
            long ans = Math.abs(sum1-sum2);
            if(ans < min){
                min = ans;
                k = i;
            }
        }
        return k;
    }
}