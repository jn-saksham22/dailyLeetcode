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
    ArrayList<Integer> modes = new ArrayList<>();
    int cnt = 0, maxCnt = 0, prev = 0;
    Boolean first = true;
    public int[] findMode(TreeNode root) {
        if(root.left == null && root.right == null){
            return new int[]{root.val};
        }
        dfs(root);

        
        int ans[] = new int[modes.size()];
        
        for(int i=0;i<modes.size();i++){
            ans[i] = modes.get(i);
        }

        return ans;
    }
    private void dfs(TreeNode root){
        if(root == null){
            return;
        }
        dfs(root.left);

        if(first || root.val != prev){
            cnt = 1;
            first = false;
        }else{
            cnt ++ ;
        }

        if(cnt > maxCnt){
            maxCnt = cnt;
            modes.clear();
            modes.add(root.val);
        }else if(cnt  == maxCnt){
            modes.add(root.val);
        }
        prev = root.val;
        dfs(root.right);
    }
}