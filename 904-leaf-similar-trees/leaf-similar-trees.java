/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        solve(root1,arr1);
        solve(root2,arr2);
        if(arr1.size() != arr2.size()){
            return false;
        }

        while(arr1.size() > 0){
            int a = arr1.remove(0);
            int b = arr2.remove(0);
            if(a != b)return false;
        }
        return true;  
    }
    public void solve(TreeNode root, List<Integer> arr){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
            arr.add(root.val);
            return;
        }
        solve(root.left,arr);
        solve(root.right,arr);
    }
}