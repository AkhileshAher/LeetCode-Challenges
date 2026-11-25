class Solution {
    public int[] sortedSquares(int[] nums) {
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        
        int n = nums.length;
        for(int i=0;i<n;i++) {
            if(nums[i] >= 0) {
                pos.add(nums[i] * nums[i]);
            } else {
                neg.add(nums[i] * nums[i]);
            }
        }

        if(pos.size() == 0) {
            int idx = n-1; 
            for(int num : neg) {
                nums[idx--] = num; 
            }
            return nums;
        }

        if(neg.size() == 0) {
            int idx = 0;
            for(int num : pos) {
                nums[idx++] = num;
            }
            return nums;
        }

        int idx = 0;
        int i = 0, j = neg.size()-1;
        while(i < pos.size() && j >= 0) {
            if(pos.get(i) < neg.get(j)) {
                nums[idx++] = pos.get(i);
                i++;
            } else {
                nums[idx++] = neg.get(j);
                j--;
            }
        }

        while(i < pos.size()) {
            nums[idx++] = pos.get(i);
            i++;
        }

        while(j >= 0) {
            nums[idx++] = neg.get(j);
            j--;
        }
        return nums;
    }
}