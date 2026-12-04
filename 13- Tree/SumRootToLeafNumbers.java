
/*
Problem Name: Sum Root to Leaf Numbers
LeetCode Number: 129
Difficulty: Medium
Pattern: Binary Tree - DFS / Running Number / Recursion

Approach:
1. Create a global variable globalsum initialized to 0.
   It stores the sum of all root-to-leaf numbers.

2. Create a helper method that accepts:
   - node: Current node being visited.
   - sum: Number constructed from root to current node.

3. If the current node is null, return because
   there is no node to process.

4. Construct the number by appending the current digit:
   sum = (sum * 10) + node.val

5. Check whether the current node is a leaf:
   - Its left child must be null.
   - Its right child must be null.

6. If it is a leaf:
   - The current root-to-leaf number is complete.
   - Add that number to globalsum.

7. Recursively explore both subtrees:
   - First explore the left subtree.
   - Then explore the right subtree.
   Each recursive call receives its own copy of sum.

8. In the main method:
   - Call helper with the root and initial sum = 0.
   - Return globalsum.

Key Observations:
- Every node contains a digit from 0 to 9.
- A root-to-leaf path represents one complete number.
- Multiplying the running number by 10 shifts its
  existing digits to the left.
- Adding node.val appends the current digit.
- Only leaf nodes represent completed numbers.
- Both left and right subtrees must be explored.
- sum is an int primitive passed by value, so each
  recursive call gets its own copy.
- No manual backtracking or subtraction is required.
- globalsum stores the total of all completed numbers.

Complexity Analysis:
Time Complexity: O(n), where n is the number of nodes.
Every node is visited exactly once.

Auxiliary Space: O(h), where h is the height of the tree.
This space is used by the recursion call stack.

*/

class Solution {
    int globalsum =0;

    public void helper(TreeNode node,int sum){
        if(node == null)
            return;
        sum =(sum*10)+node.val;
        if(node.left == null && node.right == null ){
            globalsum+=sum;
        }

        helper(node.left,sum);
        helper(node.right,sum);
    }

    public int sumNumbers(TreeNode root) {
        helper(root,0);

        return globalsum;
    }
}
