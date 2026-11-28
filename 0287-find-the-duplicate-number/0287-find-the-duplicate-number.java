class Solution {
    public int findDuplicate(int[] nums) {
        int sp = 0;
        int fp = 0;

        do {
            sp = nums[sp];
            fp = nums[nums[fp]];
        } while(sp != fp);

        sp = 0;

        while(sp != fp) {
            sp = nums[sp];
            fp = nums[fp];
        }

        return sp;
    }
}