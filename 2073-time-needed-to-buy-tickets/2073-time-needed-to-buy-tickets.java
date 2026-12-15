class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int n = tickets.length, time = 0;

        for (int i = 0; i < n; i++) {
            // For tickets required by person less than k index
            if (i <= k)
                time += Math.min(tickets[i], tickets[k]);

            // For tickets required by person greater than k index
            else
                time += Math.min(tickets[i], tickets[k] - 1);
        }

        return time;
    }
}