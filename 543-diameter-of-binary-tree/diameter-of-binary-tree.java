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
    public int diameterOfBinaryTree(TreeNode root) {
        // if(root == null) return 0;
        int[] total = new int[1];

        solve(root,total);
        return total[0];
    }
    public int solve(TreeNode root, int[] total){
        if(root == null) return 0;

        int left = solve(root.left,total);
        int right = solve(root.right, total);
        total[0] = Math.max(total[0],left+right);
        return 1+ Math.max(left,right); 
    }
}