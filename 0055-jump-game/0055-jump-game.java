class Solution {

    // boolean ans=false;

    // boolean help(int[] nums,int start){
    //     if(start==nums.length-1) return true;
    //     else if(start>nums.length-1) return false;
    //     else if(nums[start]==0) return false;

    //     for(int i=nums[start];i>0;i--){
    //         ans=ans|help(nums,start+i);
    //     }



    // }

    public boolean canJump(int[] nums) {
        
        // help(nums,0);


        // return ans;

        
        int maxReach=0;
        for(int i=0;i<nums.length;i++){
            if(i>maxReach) return false;

            maxReach=Math.max(maxReach,i+nums[i]);
            if(maxReach>=nums.length-1) return true;
        }

        return true;

    }
}