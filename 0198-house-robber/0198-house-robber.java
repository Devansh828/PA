class Solution {

    int ans=0;

    void help(int[] nums,int prev,int curr,int sum){
        if(curr==nums.length) return;

        ans=Math.max(ans,sum);

        if(prev!=curr-1){
            help(nums,curr,curr+1,sum+nums[curr]);
        }

        
        help(nums,prev,curr+1,sum);



    }

    public int rob(int[] nums) {
        // help(nums,-2,0,0);
        // return ans;

        int n=nums.length;
        if(n==1) return nums[0];

        int[] dp=new int[n];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);

        for(int i=2;i<n;i++){
            int pick=nums[i]+dp[i-2];
            int notPick=dp[i-1];
            dp[i]=Math.max(pick,notPick);
        }

        return dp[n-1];

    }
}