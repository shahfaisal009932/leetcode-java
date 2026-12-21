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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);
        boolean reverse = false;

        while(!qu.isEmpty()){
            int size = qu.size();
            List<Integer> temp = new ArrayList<>();

            for(int i=0; i<size; i++){
                TreeNode node = qu.remove();
                temp.add(node.val);

                if(node.left != null) qu.add(node.left);
                if(node.right != null) qu.add(node.right);
            }
            if(reverse) Collections.reverse(temp);

            ans.add(temp);
            reverse = !reverse;
        }
        return ans;
    }
}