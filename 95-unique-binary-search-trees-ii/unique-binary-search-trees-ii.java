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
    HashMap<String,List<TreeNode>>hm=new HashMap<>();
    public List<TreeNode> solve(int st,int end){
        if(st > end){
            List<TreeNode>li=new ArrayList<>();
            li.add(null);
            return li;
        }

        if(st == end){
            List<TreeNode>li=new ArrayList<>();
            li.add(new TreeNode(st));
            return li;
        }

        String str1=st+"_"+end;

        if(hm.containsKey(str1)){
            return hm.get(str1);
        }
        
        List<TreeNode>result=new ArrayList<>();
        for(int i=st;i<=end;i++){
            List<TreeNode>lft=solve(st,i-1);
            List<TreeNode>rit=solve(i+1,end);

            for(int j=0;j<lft.size();j++){
                for(int k=0;k<rit.size();k++){
                    TreeNode lftNode=lft.get(j);
                    TreeNode ritNode=rit.get(k);
                    TreeNode rootNode=new TreeNode(i);

                    rootNode.left=lftNode;
                    rootNode.right=ritNode;

                    result.add(rootNode);
                }
            }            
        }

        String str=st+"_"+end;
        hm.put(str,result);

        return result;
    }
    public List<TreeNode> generateTrees(int n) {
        return solve(1,n);
    }
}