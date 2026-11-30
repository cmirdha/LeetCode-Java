/*
Problem: Lowest Common Ancestor of a Binary Tree
LeetCode: 236
Difficulty: Medium

Pattern:
Binary Tree + DFS + Recursion + Information
Returning Upward

--------------------------------------------------
1. PROBLEM
--------------------------------------------------

Find the lowest common ancestor (LCA) of two nodes
p and q.

The LCA is the lowest node that is an ancestor of
both p and q.

A node can also be its own ancestor.

--------------------------------------------------
2. INTUITION
--------------------------------------------------

Every node asks its left and right subtrees:

Did you find p or q?

Each subtree returns:
- null -> Nothing found.
- p or q -> A target was found.
- Another node -> The LCA was found.

The current node uses the returned information
to decide what to return to its parent.

--------------------------------------------------
3. BASE CASES
--------------------------------------------------

Case 1:

if(root == null)
    return null;

Nothing found in this branch.

Case 2:

if(node == p || node == q)
    return node;

We found one of the target nodes.

Return it immediately.

--------------------------------------------------
4. RECURSIVE CALLS
--------------------------------------------------

Search left:

TreeNode left =
    lowestCommonAncestor(node.left, p, q);

Search right:

TreeNode right =
    lowestCommonAncestor(node.right, p, q);

Both calls return a TreeNode or null.

--------------------------------------------------
5. FINDING THE LCA
--------------------------------------------------

Case 1:

if(left != null && right != null)

Both sides found a target.

The current node is the LCA.

Return node.

Case 2:

if(left == null && right != null)

Only right side found a target.

Return right to pass information upward.

Case 3:

if(left != null && right == null)

Only left side found a target.

Return left to pass information upward.

Case 4:

Both sides are null.

Nothing found.

Return null.

--------------------------------------------------
6. DRY RUN
--------------------------------------------------

Tree:

             3
           /   \
          5     1

Find LCA of 5 and 1.

Left recursion returns 5.
Right recursion returns 1.

Both are non-null.

Node 3 returns itself.

Answer: 3

--------------------------------------------------
7. ANCESTOR CASE
--------------------------------------------------

Find LCA of 5 and 4.

Node 5 is itself p.

It immediately returns 5.

Node 3 receives:

left = 5
right = null

It returns 5.

Answer: 5

--------------------------------------------------
8. IMPORTANT PATTERN
--------------------------------------------------

The recursive method returns information upward.

null:
Nothing found.

Target node:
One target found.

LCA node:
Both targets meet at this node.

--------------------------------------------------
9. COMPLEXITY
--------------------------------------------------

Time Complexity: O(n)

Every node is visited at most once.

Auxiliary Space: O(h)

Recursive stack depends on tree height.

Balanced: O(log n)
Skewed: O(n)

--------------------------------------------------
10. ORIGINAL IMPLEMENTATION
--------------------------------------------------
*/

class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        TreeNode node = root;

        if(root == null)
            return null;

        if(node == p || node ==q)
            return node;

        TreeNode left = lowestCommonAncestor(node.left, p, q);
        TreeNode right = lowestCommonAncestor(node.right, p, q);

        if(left!= null && right!=null)
            return node;

        if(left == null && right != null)
            return right;

        if(left !=null && right == null)
            return left;

        return null;
    }
}