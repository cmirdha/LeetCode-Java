
/*
Problem Name: Path Sum II
LeetCode Number: 113
Difficulty: Medium
Pattern: Binary Tree - DFS / Backtracking / Running Sum

Approach:
1. Create a helper method that accepts:
   - node: Current node being visited.
   - target: Required path sum.
   - list: Stores all valid root-to-leaf paths.
   - sublist: Stores the current path.
   - sum: Running sum of the current path.

2. If the current node is null, return because
   there is no node to process.

3. Add the current node's value to the current path:
   sublist.add(node.val)

4. Add the current node's value to the running sum:
   sum += node.val

5. Check whether the current node is a leaf:
   - Its left child must be null.
   - Its right child must be null.

6. If it is a leaf and the running sum equals target:
   - Create a copy of sublist.
   - Add that copy to list.
   This preserves the completed path even when sublist
   is modified during backtracking.

7. Recursively explore both subtrees:
   - First explore the left subtree.
   - Then explore the right subtree.
   Both calls are required because we need all valid paths.

8. After exploring both subtrees, backtrack:
   - Remove the current node from sublist.
   This restores the path to its previous state.

9. In the main method:
   - Initialize list to store valid paths.
   - Initialize sublist to store the current path.
   - Call helper with an initial sum of 0.
   - Return list containing all valid paths.

Key Observations:
- A valid path must start at the root and end at a leaf.
- Checking the sum is meaningful only at a leaf.
- sublist represents the current root-to-node path.
- list stores all completed valid paths.
- new ArrayList<>(sublist) creates an independent copy.
  Without this copy, later backtracking would modify
  previously stored paths.
- Both left and right subtrees must be explored because
  the problem asks for all valid paths.
- Backtracking removes the current node after exploring
  its children, restoring the previous path.
- sum is an int primitive passed by value, so each
  recursive call receives its own copy.
- No manual subtraction is needed when backtracking.

Complexity Analysis:
Time Complexity: O(n + K * h), where:
- n = number of nodes.
- K = number of valid paths.
- h = height of the tree.
The traversal visits each node once, and copying each
valid path takes at most O(h) time.

Auxiliary Space: O(h), due to the recursion stack
and the current path, excluding the returned result.

*/

class Solution {
    public void helper(TreeNode node, int target, List<List<Integer>> list, List<Integer> sublist, int sum) {
        if (node == null)
            return;

        sublist.add(node.val);
        sum += node.val;

        if (node.left == null && node.right == null) {
            if (sum == target) {
                list.add(new ArrayList<>(sublist));
            }
        }
        helper(node.left, target, list, sublist, sum);
        helper(node.right, target, list, sublist, sum);
        sublist.remove(sublist.size() - 1);

    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();

        helper(root, targetSum, list, sublist, 0);
        return list;
    }
}
