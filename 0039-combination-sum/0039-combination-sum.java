class Solution {

    private void help(int[] candidates,int target,int index,List<Integer> help, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(help));
            return;
        }
        if(index==candidates.length || target<0) return;

        // for(int i=start;i<candidates.length;i++){
            help.add(candidates[index]);
            help(candidates,target-candidates[index],index,help,ans);
            help.removeLast();
        // }
        help(candidates,target,index+1,help,ans);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> help=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        help(candidates,target,0,help,ans);
        return ans;
    }
}