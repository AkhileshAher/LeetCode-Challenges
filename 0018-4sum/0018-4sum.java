class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);

        for(int i=0;i<n-3;i++) {

            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            for(int j=i+1;j<n-2;j++) {
                
                if(j > i+1 && nums[j] == nums[j-1]) {
                    continue;
                }

                int lp = j+1;
                int rp = n-1;
                while(lp < rp) {
                    long sum =(long) nums[i] + nums[j] + nums[lp];
                    long required =(long) target - sum;
                    if(required == nums[rp]) {
                        ans.add(List.of(nums[i],nums[j],nums[lp],nums[rp]));
                        lp++;
                        rp--;
                        while(lp < rp && nums[lp] == nums[lp-1]) {
                            lp++;
                        }

                        while(lp < rp && nums[rp] == nums[rp+1]) {
                            rp--;
                        }

                    } else if(required < nums[rp]) {
                        rp--;
                    } else {
                        lp++;
                    }

                }
            }
        }
        return ans;
    }
}