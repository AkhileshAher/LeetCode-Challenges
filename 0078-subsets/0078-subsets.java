class Solution {

    private static void allSubsets(int[] nums,int idx,List<Integer> ds,List<List<Integer>> ans) {
        if(idx == nums.length) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        ds.add(nums[idx]);
        allSubsets(nums,idx+1,ds,ans);
        ds.remove(ds.size()-1);
        allSubsets(nums,idx+1,ds,ans);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        allSubsets(nums,0,new ArrayList<>(),ans);
        return ans;
    }
}