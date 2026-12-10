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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        int level = 0;
        rightview(ans,root,0);
        return ans;

    }
    public void rightview(List<Integer> ans , TreeNode root , int level){

        if(root == null){
            return ;
        }

        if(ans.size() == level){
            ans.add(root.val);
        }

        rightview(ans,root.right , level +1);
        rightview(ans,root.left , level+1);

    }
}