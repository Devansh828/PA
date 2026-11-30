class Solution {
    public int rob(int[] nums) {
        // approach: Break Circular Array

        // Case 1: first house rob
        // Case 2: index 1 to n-1   means last house rob

        int n=nums.length;
        if(n==1) return  nums[0];

        int case1=robL(nums,0,n-2);
        int case2=robL(nums,1,n-1);
        return Math.max(case1,case2);
    }

    public int robL(int[] nums,int start, int end){
        int prev2=0;
        int prev1=0;
        for(int i=start;i<=end;i++){
            int pick=nums[i]+prev2;
            int noPick=prev1;
            int curr=Math.max(pick,noPick);
            prev2=prev1;
            prev1=curr;
        }

        return prev1;
    }
}