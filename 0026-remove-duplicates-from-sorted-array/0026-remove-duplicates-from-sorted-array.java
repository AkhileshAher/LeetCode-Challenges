class Solution {
    public int removeDuplicates(int[] nums) {
        int lp = 0,rp = 1;
        int n = nums.length;
        while(rp < n) {
            if(nums[rp] != nums[rp-1]) {
                lp++;
                nums[lp] = nums[rp];
            }
            rp++;
        }
        return lp+1;
    }
}