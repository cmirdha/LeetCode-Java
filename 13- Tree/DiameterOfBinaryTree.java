
/*
Problem Name: Diameter of Binary Tree
LeetCode Number: 543
Difficulty: Easy
Pattern: Binary Tree - DFS / Postorder Recursion

Approach:
1. Maintain a global variable diameter initialized to 0.
2. Use a recursive helper method to calculate subtree height.
3. If the current node is null, return height 0.
4. Recursively calculate the left subtree height.
5. Recursively calculate the right subtree height.
6. Calculate the diameter passing through the current node:
   left + right.
7. Update the global diameter using Math.max().
8. Return the current subtree height:
   1 + max(left, right).
9. After recursion completes, return the global diameter.

Key Observations:
- Diameter is measured in edges, not nodes.
- The longest path may or may not pass through the root.
- Every node can be a possible turning point for the diameter.
- left + right calculates the diameter passing through
  the current node.
- 1 + max(left, right) calculates the height returned
  to the parent.
- Postorder traversal is required because child heights
  must be calculated before processing the current node.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.

*/

class Solution {
    int diameter  =0;

    public int helper(TreeNode node ){
        if(node == null)
            return 0;

        int left = helper(node.left);
        int right = helper(node.right);

        diameter  =  Math.max(diameter,left+right);

        return 1+Math.max(left,right);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        int res =helper(root);
        return diameter;
    }
}
