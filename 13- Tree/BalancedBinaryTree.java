
/*
Problem Name: Balanced Binary Tree
LeetCode Number: 110
Difficulty: Easy
Pattern: Binary Tree - DFS / Postorder Recursion

Approach:
1. Create a Pair class containing:
   - height: Height of the current subtree.
   - isBalanced: Whether the current subtree is balanced.
2. Use postorder recursion to process left and right subtrees first.
3. If the current node is null, return Pair(0, true).
4. Get the height and balance status of both subtrees.
5. Calculate the current height:
   1 + max(left.height, right.height)
6. Check three conditions:
   - Left subtree is balanced.
   - Right subtree is balanced.
   - Absolute difference between left and right heights <= 1.
7. Return the current height and balance status using Pair.
8. Finally, return the isBalanced value from the root.

Key Observations:
- A null node has height 0 and is balanced.
- Every node must satisfy the height difference condition.
- Checking only the root is insufficient.
- Postorder is used because the parent needs information
  from both children before calculating its result.
- Pair allows us to return two values from one recursive call.
- Each node is visited only once.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.

*/

class Solution {

    class Pair {
        int height;
        boolean isBalanced;

        Pair(int height, boolean isBalanced) {
            this.height = height;
            this.isBalanced = isBalanced;
        }
    }

    public boolean isBalanced(TreeNode root) {
        return helper(root).isBalanced;
    }

    private Pair helper(TreeNode root) {

        if (root == null) {
            return new Pair(0, true);
        }

        Pair left = helper(root.left);
        Pair right = helper(root.right);

        int height = 1 + Math.max(left.height, right.height);

        boolean isBalanced =
                left.isBalanced &&
                        right.isBalanced &&
                        Math.abs(left.height - right.height) <= 1;

        return new Pair(height, isBalanced);
    }
}
