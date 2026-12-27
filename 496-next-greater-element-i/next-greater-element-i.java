class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];
        for(int i=0; i<nums1.length; i++){
            int val = nums1[i];
            boolean flag = false;
            int ansVal = -1;
            for(int j=0;j<nums2.length; j++){
                if(flag && val<nums2[j]){
                    ansVal = nums2[j];
                    break;
                }
                if(val == nums2[j]){
                    flag = true;
                }
            }
            ans[i] = ansVal;
        }
        return ans; 
    }
}