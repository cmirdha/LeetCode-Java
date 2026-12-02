
/*
Problem Name: Maximum Depth of Binary Tree
LeetCode Number: 104
Difficulty: Easy
Pattern: Binary Tree - DFS / Recursion

Approach:
1. Use recursion to find the maximum depth.
2. Maintain the current level while moving down the tree.
3. If the node is null or a leaf node, return the current level.
4. If only the right child exists, recursively explore the right child.
5. If only the left child exists, recursively explore the left child.
6. If both children exist:
   - Calculate the depth of the left subtree.
   - Calculate the depth of the right subtree.
   - Choose the greater depth using Math.max().
7. Add 1 in maxDepth() to convert edge count into node count.

Key Observations:
- A leaf node has no children.
- If only one child exists, follow that child.
- If both children exist, explore both.
- Maximum depth is the longest root-to-leaf path.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.

*/

class Solution {
    public int helper(TreeNode node, int  level){
        //Base case
        if(node == null ||  ( node.left == null && node.right == null))
            return level;

        //if left node is null we will find the right node of the tree
        if(node.left == null && node.right!=null)
            return helper(node.right,level+1);

        //if right node is null we will find the right node of the tree
        if(node.left != null && node.right==null)
            return helper(node.left,level+1);

        if(node.left != null && node.right!=null){
            int left =  helper(node.left,level+1);
            int right =  helper(node.right,level+1);
            level = Math.max(left,right);
        }


        return level;

    }

    public int maxDepth(TreeNode root) {

        if(root == null)
            return 0;

        return helper(root, 0)+1;

    }
}
