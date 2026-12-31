class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int flips=0;
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<nums.length;i++){
            if(!q.isEmpty() && q.peek()<i) q.poll();

            if(q.size()%2==nums[i]){
                if(i+k-1>=nums.length) return -1;

                q.offer(i+k-1);
                flips++;
            }
        }
        return flips;
    }
}