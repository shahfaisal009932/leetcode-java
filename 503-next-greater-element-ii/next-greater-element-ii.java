class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];

        for(int i=0; i<n; i++){

            int val = nums[i];
            int idx = (i+1) % n;
            int ansVal = -1;

            while(idx != i){
                if(nums[idx] > val){
                    ansVal = nums[idx];
                    break;
                }
                idx = (idx + 1) % n;
            }
            ans[i] = ansVal;
        }
        return ans;
        
    }
}