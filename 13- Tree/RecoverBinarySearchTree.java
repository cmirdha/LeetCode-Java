
/*
Problem Name: Recover Binary Search Tree
LeetCode Number: 99
Difficulty: Medium
Pattern: Binary Tree - DFS / Inorder Traversal

Approach:
1. A valid BST produces a sorted sequence during inorder traversal.
2. Use inorder traversal to identify misplaced nodes.
3. Maintain three TreeNode references:
   - prev: Previously visited node.
   - first: First misplaced node.
   - second: Second misplaced node.
4. During inorder traversal, compare prev.val with node.val.
5. If prev.val > node.val, a violation is found.
6. If first is null, assign first = prev.
7. Assign second = node every time a violation occurs.
8. After traversal, swap the values of first and second.

Key Observations:
- Inorder traversal of a valid BST produces ascending values.
- A violation occurs when prev.val > node.val.
- Adjacent swapped values produce one violation.
- Non-adjacent swapped values produce two violations.
- first is assigned only once.
- second is updated whenever a violation is found.
- Only node values are swapped; tree structure remains unchanged.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(h), due to recursion stack.
Extra Space: O(1), for the three node references.

*/

class Solution {
    TreeNode first = null ;
    TreeNode second= null;
    TreeNode prev = null;

    public void helper(TreeNode node){
        if(node == null)
            return;

        helper(node.left);
        if(prev != null && prev.val > node.val){
            if(first == null)
                first = prev;
            second = node;
        }

        prev= node;

        helper(node.right);

    }

    public void recoverTree(TreeNode root) {

        helper(root);

        int temp = first.val;
        first.val = second.val;
        second.val = temp;

    }
}
