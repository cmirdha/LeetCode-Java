/*
Problem Name: Kth Smallest Element in a BST
LeetCode Number: 230
Difficulty: Medium

Pattern:
Binary Search Tree + Inorder Traversal

Approach:
Inorder Traversal + ArrayList

--------------------------------------------------
PROBLEM UNDERSTANDING
--------------------------------------------------

We are given the root of a Binary Search Tree (BST)
and an integer k.

We need to return the kth smallest value.

For example:

Tree:

          5
        /   \
       3     6
      / \     \
     2   4     8
    /
   1

If k = 3:

Sorted values:

1, 2, 3, 4, 5, 6, 8

The third smallest value is 3.

--------------------------------------------------
KEY OBSERVATION
--------------------------------------------------

Inorder traversal of a BST produces values
in ascending sorted order.

Inorder:

Left → Node → Right

Because:

1. Left subtree values are smaller.
2. Current node comes next.
3. Right subtree values are greater.

Therefore, we can collect all values using
inorder traversal and return list.get(k - 1).

--------------------------------------------------
APPROACH
--------------------------------------------------

1. Create an empty ArrayList.

2. Perform inorder traversal.

3. Visit the left subtree first.

4. Add the current node's value to the list.

5. Visit the right subtree.

6. After traversal, the list contains all values
   in ascending order.

7. Return the element at index k - 1.

--------------------------------------------------
STEP-BY-STEP LOGIC
--------------------------------------------------

BASE CASE:

if(root == null)

If the current node is null, there is nothing
to visit.

Return to the previous recursive call.

LEFT SUBTREE:

helper(root.left, list);

Visit all smaller values first.

CURRENT NODE:

list.add(root.val);

Add the current node after completing its left
subtree.

RIGHT SUBTREE:

helper(root.right, list);

Visit all greater values after the current node.

MAIN METHOD:

Create an empty list.

Perform inorder traversal.

Return list.get(k - 1).

--------------------------------------------------
WHY k - 1?
--------------------------------------------------

k is counted starting from 1.

ArrayList indexing starts from 0.

Therefore:

1st smallest → index 0
2nd smallest → index 1
3rd smallest → index 2
4th smallest → index 3

So the correct index is k - 1.

--------------------------------------------------
DRY RUN
--------------------------------------------------

Tree:

          5
        /   \
       3     6
      / \     \
     2   4     8
    /
   1

k = 3

Inorder traversal:

1 → 2 → 3 → 4 → 5 → 6 → 8

List:

[1, 2, 3, 4, 5, 6, 8]

Return:

list.get(3 - 1)

list.get(2)

Answer = 3

--------------------------------------------------
KEY OBSERVATIONS
--------------------------------------------------

1. Inorder traversal of BST produces sorted values.

2. No additional sorting is required.

3. The kth smallest value is at index k - 1.

4. ArrayList get(index) takes O(1) time.

5. This solution visits every node.

6. We can optimize by stopping inorder traversal
   once the kth element is reached.

--------------------------------------------------
COMPLEXITY ANALYSIS
--------------------------------------------------

Time Complexity: O(n)

Every node is visited once.

Auxiliary Space: O(n)

The ArrayList stores all n values.

The recursion stack uses O(h) additional space.

--------------------------------------------------
ORIGINAL JAVA IMPLEMENTATION
--------------------------------------------------
*/

class Solution {

    public void helper(TreeNode root, List<Integer> list){

        if(root == null)
            return;
        helper(root.left,list);
        list.add(root.val);
        helper(root.right,list);

    }
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        helper(root,list);

        return list.get(k-1);


    }
}