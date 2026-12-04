
/*
Problem Name: Binary Tree Maximum Path Sum
LeetCode Number: 124
Difficulty: Hard
Pattern: Binary Tree - DFS / Postorder Recursion / Global Maximum

Approach:
1. Create a global variable globalsum initialized to
   Integer.MIN_VALUE.
   It stores the maximum path sum found in the tree.

2. Create a helper method that accepts:
   - node: Current node being visited.

3. If the current node is null, return 0 because
   a null node contributes nothing to the path.

4. Recursively calculate the best left and right
   subtree contributions:
   - left = Math.max(0, helper(node.left))
   - right = Math.max(0, helper(node.right))

5. Use Math.max(0, ...) to ignore negative contributions
   because adding a negative value would reduce the path sum.

6. Calculate the maximum path passing through the
   current node:
   localsum = node.val + left + right

   This path can use both left and right contributions.

7. Update the global maximum:
   globalsum = Math.max(globalsum, localsum)

8. Return the maximum single-branch path:
   node.val + Math.max(left, right)

   Only one child contribution can be returned because
   the parent may extend this path. Returning both sides
   would create a branching path, which is invalid.

9. In the main method:
   - Call helper(root).
   - Return globalsum.

Key Observations:
- A path can start and end at any nodes in the tree.
- A path does not have to pass through the root.
- A path cannot branch or visit the same node twice.
- Postorder is used because the current node needs
  the results from both its left and right subtrees.
- Negative subtree contributions are ignored using
  Math.max(0, helper(...)).
- The complete path through a node can use both children.
- The value returned to the parent can use only one child.
- globalsum tracks the best complete path found anywhere.
- Integer.MIN_VALUE is used so that trees containing
  only negative values are handled correctly.
- Every node is processed exactly once.

Complexity Analysis:
Time Complexity: O(n), where n is the number of nodes.
Every node is visited exactly once.

Auxiliary Space: O(h), where h is the height of the tree.
This space is used by the recursion call stack.

*/

class Solution {
    int globalsum =Integer.MIN_VALUE;

    public int helper(TreeNode node){
        if(node == null)
            return 0;

        int left =Math.max(0,helper(node.left));
        int right= Math.max(0,helper(node.right));

        int localsum = node.val+left+right;

        globalsum = Math.max(globalsum, localsum);

        return node.val+Math.max(left,right);
    }

    public int maxPathSum(TreeNode root) {
        helper(root);
        return globalsum;
    }
}
