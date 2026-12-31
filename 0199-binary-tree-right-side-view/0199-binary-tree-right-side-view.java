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
        List<Integer> list = new ArrayList();
        if(root == null){
            return list;
        }
        Deque<TreeNode> qeue = new ArrayDeque();
        qeue.offer(root);
        while(!qeue.isEmpty()){
            int len = qeue.size();
            for(int  i= 0;i<len;i++){
                    TreeNode last = qeue.poll();
                if(i == len-1){
                    list.add(last.val);
                }
                if( last.left != null){
                    qeue.offer(last.left);
                }
                if( last.right != null){
                    qeue.offer(last.right);
                }
            }
        }
        return list;
    }
}