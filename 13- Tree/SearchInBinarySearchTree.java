/*
Problem Name: Search in a Binary Search Tree
LeetCode Number: 700
Difficulty: Easy

Pattern: Binary Search Tree (BST)

Approach:
Iterative BST Search using while loop.

--------------------------------------------------
PROBLEM UNDERSTANDING
--------------------------------------------------

We are given the root of a Binary Search Tree (BST)
and a target value val.

We need to find the node whose value equals val.

If found, return the node containing that value,
along with its subtree.

If the value doesn't exist, return null.

BST PROPERTY:

For every node:

- Left subtree contains smaller values.
- Right subtree contains greater values.

Because of this property, we don't need to search
both sides.

--------------------------------------------------
APPROACH
--------------------------------------------------

1. Start searching from the root.

2. If the current node is null, the value doesn't
   exist. Return null.

3. If current node's value equals the target,
   return the current node.

4. If target is smaller than current node's value,
   move to the left child.

5. Otherwise, move to the right child.

6. Continue until the target is found or root
   becomes null.

--------------------------------------------------
STEP-BY-STEP LOGIC
--------------------------------------------------

while(root != null)

Continue searching while the current node exists.

if(root.val == val)

The target has been found.
Return the current node.

else if(val < root.val)

The target is smaller than the current node.

According to the BST property, search the left
subtree.

root = root.left;

else

The target is greater than the current node.

Search the right subtree.

root = root.right;

return null;

If the loop terminates, root has become null.

This means the target value doesn't exist in
the BST.

--------------------------------------------------
DRY RUN
--------------------------------------------------

Tree:

          4
        /   \
       2     7
      / \   / \
     1   3 6   9

Target = 6

Step 1:

Current node = 4

4 == 6 → false
6 < 4  → false

Move right.

Current node = 7

Step 2:

7 == 6 → false
6 < 7  → true

Move left.

Current node = 6

Step 3:

6 == 6 → true

Return the current node.

Target found!

--------------------------------------------------
KEY OBSERVATIONS
--------------------------------------------------

1. We only visit one branch at every node.

2. BST property eliminates unnecessary searching.

3. We return the TreeNode, not just its value.

4. If the target doesn't exist, root eventually
   becomes null.

5. This is an iterative solution.

6. No recursion or additional data structure
   is required.

--------------------------------------------------
COMPLEXITY ANALYSIS
--------------------------------------------------

Time Complexity: O(h)

h = height of the BST.

Balanced BST:
O(log n)

Worst case (skewed BST):
O(n)

Space Complexity: O(1)

Only a few variables are used.
No recursion stack or extra data structures.

--------------------------------------------------
ORIGINAL JAVA IMPLEMENTATION
--------------------------------------------------
*/

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        while(root!=null){
            if(root.val==val){
                return root;
            }
            else if(val<root.val){
                root=root.left;
            }
            else{
                root=root.right;
            }
        }
        return null;
    }
}