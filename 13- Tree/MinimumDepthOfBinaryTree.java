
/*
Problem Name: Minimum Depth of Binary Tree
LeetCode Number: 111
Difficulty: Easy
Pattern: Binary Tree - DFS / Recursion

Approach:
1. Use recursion to find the minimum depth.
2. Maintain the current level while moving down the tree.
3. If the current node is null or a leaf node, return the current level.
4. If only the right child exists, recursively explore the right child.
5. If only the left child exists, recursively explore the left child.
6. If both children exist:
   - Find the minimum depth of the left subtree.
   - Find the minimum depth of the right subtree.
   - Return the smaller depth.
7. Add 1 in minDepth() to convert the edge count into node count.

Key Observations:
- A leaf node has no left and no right child.
- A missing child must not be treated as the shortest path.
- If only one child exists, we must follow that child.
- If both children exist, we can safely choose the smaller depth.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.

*/

class Solution {
    public int helper(TreeNode root , int level){

        if(root == null || ( root.left == null && root.right == null))
            return level;

        if( root.left == null && root.right != null){
            level =  helper( root.right , level+1);
        }
        if( root.left != null && root.right == null){
            level =  helper( root.left , level+1);
        }

        if( root.left != null && root.right != null){
            int left =  helper( root.left , level+1);
            int right =  helper( root.right , level+1);

            level = Math.min(left,right);
        }

        return level;

    }

    public int minDepth(TreeNode root) {

        int result = helper(root,0);

        if(root == null)
            return 0;

        return result+1;
    }
}
