class Solution {

    private static void allSubsets(int[] nums, int idx, List<Integer> ds, List<List<Integer>> ans) {
        ans.add(new ArrayList<>(ds));
        for(int i=idx;i<nums.length;i++) {
            if(i != idx && nums[i-1] == nums[i]) continue;
            ds.add(nums[i]);
            allSubsets(nums, i + 1, ds, ans);
            ds.remove(ds.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        allSubsets(nums, 0, new ArrayList<>(), ans);
        return ans;
    }
}