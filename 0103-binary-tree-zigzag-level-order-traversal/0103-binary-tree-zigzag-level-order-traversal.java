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
       List<List<Integer>> ans = new ArrayList();
        if(root == null){
          return ans;  
        }
        Deque<TreeNode> queue = new ArrayDeque();
        queue.offer(root);
        int level = 0;
        while(!queue.isEmpty()){
            List<Integer> list = new ArrayList();
            int len = queue.size();
            for(int i = 0 ; i< len;i++){
                TreeNode first = queue.poll();
                list.add(first.val);
                if(first.left != null){
                    queue.offer(first.left);
                }
                if(first.right != null){
                    queue.offer(first.right);
                }
                
            }
            if(level%2 != 0){
                    Collections.reverse(list);
                }
                level++;
                ans.add(list);

        }
        return ans;
    }
}