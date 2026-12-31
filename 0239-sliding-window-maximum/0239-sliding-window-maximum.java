class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans=new int[nums.length-k+1];
        Deque<Integer> d=new ArrayDeque<>();
        int ans_index=0;
        for(int i=0;i<k-1;i++){
            if(d.isEmpty()){
                d.addLast(i);
            }
            else{
                while(!d.isEmpty() && nums[i]>nums[d.peekLast()])
                    d.removeLast();
                d.addLast(i);
            }
        }

        for(int i=k-1;i<nums.length;i++){
            while(!d.isEmpty() && nums[i]>nums[d.peekLast()])
                d.removeLast();
            d.addLast(i);

            if(d.peekFirst()<=i-k)
                d.removeFirst();
            
            ans[ans_index++]=nums[d.peekFirst()];

        }
        return ans;
    }
}