/*
Problem Name: Lowest Common Ancestor of Deepest Leaves
LeetCode Number: 1123
Difficulty: Medium

Pattern:
Binary Tree + Postorder DFS + Multiple Return Values

Approach:
Bottom-Up DFS using nodePair.

--------------------------------------------------
PROBLEM UNDERSTANDING
--------------------------------------------------

We are given a binary tree.

We need to find the Lowest Common Ancestor (LCA)
of all the deepest leaves.

Deepest leaves are the leaf nodes located at the
maximum depth of the tree.

If there is only one deepest leaf, that leaf itself
is the answer.

If deepest leaves exist in both left and right
subtrees, their LCA may be the current node.

--------------------------------------------------
APPROACH
--------------------------------------------------

Instead of finding the deepest leaves first and
then finding their LCA separately, we calculate
both pieces of information in a single DFS.

Each recursive call returns a nodePair containing:

1. node:
   The LCA of the deepest leaves in the subtree.

2. level:
   The height of the subtree.

At every node, compare the heights of its left
and right subtrees.

CASE 1: LEFT SUBTREE IS DEEPER

If left.level > right.level:

The deepest leaves exist only in the left subtree.

Return the LCA node from the left subtree.

Increase the level by 1 because we are moving
up to the current node.

CASE 2: RIGHT SUBTREE IS DEEPER

If right.level > left.level:

The deepest leaves exist only in the right subtree.

Return the LCA node from the right subtree.

Increase the level by 1.

CASE 3: BOTH SUBTREES HAVE EQUAL HEIGHT

If left.level == right.level:

The deepest leaves exist in both subtrees.

Their LCA is the current node.

Return the current node and its height.

--------------------------------------------------
WHY NODEPAIR IS USED
--------------------------------------------------

The recursive function needs to return two values:

TreeNode + Level

Java methods return one value directly.

Therefore, we create a custom class called nodePair
to store both values together.

Every recursive call returns:

(node, level)

--------------------------------------------------
BASE CASE
--------------------------------------------------

if(node == null)

Return:

new nodePair(null, 0)

An empty subtree has height 0.

--------------------------------------------------
STEP-BY-STEP LOGIC
--------------------------------------------------

1. Recursively solve the left subtree.

   nodePair left = helper(node.left);

2. Recursively solve the right subtree.

   nodePair right = helper(node.right);

3. Compare the subtree heights.

4. If the left subtree is deeper:

   Return left.node and left.level + 1.

5. If the right subtree is deeper:

   Return right.node and right.level + 1.

6. If both subtree heights are equal:

   Return the current node and left.level + 1.

--------------------------------------------------
DRY RUN
--------------------------------------------------

Tree:

           1
         /   \
        2     3
       / \   /
      4   5 6

Deepest leaves:

4, 5, 6

At node 4:

Left level  = 0
Right level = 0

Equal.

Return:

(4, 1)

At node 5:

Left level  = 0
Right level = 0

Equal.

Return:

(5, 1)

At node 2:

Left  = (4, 1)
Right = (5, 1)

Both heights are equal.

Return:

(2, 2)

At node 6:

Return:

(6, 1)

At node 3:

Left  = (6, 1)
Right = (null, 0)

Left is deeper.

Return:

(6, 2)

At node 1:

Left  = (2, 2)
Right = (6, 2)

Both heights are equal.

Therefore, node 1 is the LCA of the deepest leaves.

Return:

(1, 3)

Final answer:

1

--------------------------------------------------
KEY OBSERVATIONS
--------------------------------------------------

1. We don't need to explicitly store the deepest
   leaves in a list.

2. We don't need a separate traversal to find
   their LCA.

3. Each subtree returns both its height and
   the answer for its deepest leaves.

4. When one side is deeper, the answer comes
   from that side.

5. When both sides have equal height, the
   current node is their LCA.

6. This is a bottom-up solution because children
   return their information before the parent
   makes its decision.

--------------------------------------------------
COMPLEXITY ANALYSIS
--------------------------------------------------

Time Complexity: O(n)

Every node is visited exactly once.

Auxiliary Space: O(h)

Recursion stack depends on the height of the tree.

Balanced tree: O(log n)

Worst case (skewed tree): O(n)

--------------------------------------------------
ORIGINAL JAVA IMPLEMENTATION
--------------------------------------------------
*/

class nodePair{
    TreeNode node;
    int level;

    nodePair(TreeNode node,int level){
        this.node = node;
        this.level = level;
    }
}

class Solution {
    public nodePair  helper(TreeNode root){
        TreeNode node = root;
        if(node == null)
            return  new nodePair(null,0);

        nodePair left = helper(node.left);
        nodePair right = helper(node.right);

        if (left.level > right.level) {
            return new nodePair(left.node, left.level + 1);
        }

        if (right.level > left.level) {
            return new nodePair(right.node, right.level + 1);
        }

        return new nodePair(root, left.level + 1);

    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return  helper(root).node;
    }
}