class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;

        int nodelete = arr[0];
        int onedelete = 0;
        int ans = arr[0];
        
        for(int i=1;i<n;i++) {
            int temp = nodelete;
            nodelete = Math.max(nodelete + arr[i], arr[i]);
            onedelete = Math.max(onedelete+arr[i],temp);
            ans = Math.max(ans,Math.max(onedelete,nodelete));
        }
        return ans;
    }
}