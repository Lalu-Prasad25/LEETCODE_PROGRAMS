class Solution {
    public int maximumWealth(int[][] accounts) {
        int n = accounts.length-1;
        int m  = accounts[0].length-1;
        int sum1 =0 ;
        int sum2 =0;

        for(int i = 0 ;i<=n;i++){
            sum2 =0;
             for(int j= 0;j<=m;j++){
                sum2 += accounts[i][j];
             }
             sum1=Math.max(sum1,sum2);
             
        }
        return sum1;

    }
}