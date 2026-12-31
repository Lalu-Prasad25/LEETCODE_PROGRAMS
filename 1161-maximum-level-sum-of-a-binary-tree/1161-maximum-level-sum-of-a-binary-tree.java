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
    public int maxLevelSum(TreeNode root) {
        if(root == null){
            return 0;
        }
        List<Integer> a = new ArrayList();
        Deque<TreeNode> q = new ArrayDeque();
        q.offer(root);
        int level = 1;
        int max = Integer.MIN_VALUE;
        int index = 0;
        while(!q.isEmpty()){
            int len = q.size();
            int sum = 0;
            for(int  i = 0 ;i <len;i++){
                TreeNode r = q.poll();
                sum += r.val;
                if(r.left != null){
                    q.offer(r.left);
                }
                 if(r.right != null){
                    q.offer(r.right);
                }
            }
            if(sum > max){
                max = sum;
                index = level;
            }
            level++;
        }
        return index;
    }
}