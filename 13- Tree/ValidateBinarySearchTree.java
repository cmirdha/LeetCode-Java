
/*
Problem Name: Validate Binary Search Tree
LeetCode Number: 98
Difficulty: Medium
Pattern: Binary Tree - DFS / Recursion / Range Validation

Approach:
1. Start validation with the widest possible range:
   Long.MIN_VALUE to Long.MAX_VALUE.
2. If the current node is null, return true.
3. Check whether the current node's value is within
   the allowed range:
   min < node.val < max.
4. If the value violates the range, return false.
5. For the left subtree:
   - Keep the same minimum.
   - Update maximum to the current node's value.
6. For the right subtree:
   - Update minimum to the current node's value.
   - Keep the same maximum.
7. Both left and right subtrees must be valid.

Key Observations:
- Checking only parent-child relationships is insufficient.
- Every node must satisfy the restrictions imposed by
  all its ancestors.
- The allowed range becomes narrower as we move down.
- Duplicate values are not allowed.
- Long boundaries handle Integer.MIN_VALUE and
  Integer.MAX_VALUE correctly.
- Using && allows short-circuit evaluation.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.

*/

class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.val <= min || node.val >= max) {
            return false;
        }
        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }
}
