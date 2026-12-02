class Solution {
    public int coinChange(int[] coins, int amount) {


        int n = coins.length;

        if(amount==0) return 0;

        // if(n==1){

        //     if(coins[0]%amount==0) return coins[0]/amount;
        //     else return -1;
        // }


        int[][] dp = new int[n+1][amount+1];

        for(int i=0;i<=amount;i++){

            dp[0][i] = Integer.MAX_VALUE-1;
        }

        for(int i=1;i<=amount;i++){

            // if(i%coins[0]==0){

            //     dp[1][i] = i/coins[0];
            // }
            dp[1][i] = Integer.MAX_VALUE-1;

        }
        

        for(int i=1;i<=n;i++){

            for(int j=1;j<=amount;j++){


                if(coins[i-1]<=j){

                    dp[i][j] = Math.min(1+dp[i][j-coins[i-1]], dp[i-1][j]);
                }
                else dp[i][j] = dp[i-1][j];
            }
        }

        return dp[n][amount]==Integer.MAX_VALUE-1 ? -1 : dp[n][amount];
    }
}