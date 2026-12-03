
/*
Problem Name: Path Sum
LeetCode Number: 112
Difficulty: Easy
Pattern: Binary Tree - DFS / Running Sum / Recursion

Approach:
1. Create a helper method that accepts:
   - node: Current node being visited.
   - target: Required path sum.
   - sum: Running sum from root to current node.

2. If the current node is null, return false because
   there is no valid path through a null node.

3. Add the current node's value to the running sum:
   sum += node.val

4. Check whether the current node is a leaf:
   - Its left child must be null.
   - Its right child must be null.

5. If it is a leaf:
   - Compare the running sum with the target.
   - Return true if both are equal.
   - Otherwise, return false.

6. If it is not a leaf:
   - Recursively explore the left subtree.
   - Recursively explore the right subtree.
   - Use the OR (||) operator because finding one
     valid path is sufficient.

7. In the main method, call the helper with:
   - Root node.
   - Target sum.
   - Initial running sum = 0.

Key Observations:
- A valid path must start at the root and end at a leaf.
- Reaching an intermediate node with the target sum
  does not mean a valid path has been found.
- The running sum stores the sum of all nodes visited
  from the root to the current node.
- Java passes primitive int values by value, so every
  recursive call gets its own copy of sum.
- No manual subtraction is required during backtracking.
- The OR (||) operator allows early termination when
  either subtree finds a valid path.
- A null node returns false.
- A leaf node is identified when both children are null.

Complexity Analysis:
Time Complexity: O(n), where n is the number of nodes.
In the worst case, every node is visited.

Auxiliary Space: O(h), where h is the height of the tree.
This space is used by the recursion call stack.

*/

class Solution {
    public boolean helper(TreeNode node, int target, int sum){
        if(node == null){
            return false;
        }
        sum+=node.val;

        if(node.left == null && node.right == null){
            if(sum == target)
                return  true;
            else
                return false;
        }
        return helper(node.left,target,sum)  || helper(node.right,target,sum);

    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return helper(root,targetSum,0);

    }
}
