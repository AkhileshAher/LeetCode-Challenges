class Solution {

    static void getPermutation(int[] nums, boolean[] vis, List<Integer> list, List<List<Integer>> ans) {

        if (list.size() == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!vis[i]) {
                vis[i] = true;
                list.add(nums[i]);
                getPermutation(nums, vis, list, ans);
                vis[i] = false;
                list.remove(list.size() - 1);
                vis[i] = false;
            }
        }

    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        boolean[] vis = new boolean[n];

        getPermutation(nums, vis, new ArrayList<>(), ans);
        return ans;
    }
}