class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<tickets.length;i++){
            q.offer(i);
        }
        int count=0;
        while(!q.isEmpty()){
            int index=q.poll();
            if(index==k && tickets[index]==1) {
                return ++count;
            }
            tickets[index]--;
            count++;

            if(tickets[index]!=0)
            q.offer(index);
        }

        return count;
    }
}