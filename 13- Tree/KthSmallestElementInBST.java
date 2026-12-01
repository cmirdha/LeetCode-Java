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

/*
Problem Name: Kth Smallest Element in a BST
LeetCode Number: 230
Difficulty: Medium

Pattern:
BST + Inorder Traversal + Early Stopping

Approach:
Inorder Traversal with a list and pruning.

--------------------------------------------------
PROBLEM UNDERSTANDING
--------------------------------------------------

We are given a Binary Search Tree and an integer k.

We need to find the kth smallest element.

Inorder traversal of a BST produces values
in ascending order.

Therefore, the kth element visited during
inorder traversal is the kth smallest element.

--------------------------------------------------
APPROACH
--------------------------------------------------

1. Create an empty list.

2. Perform inorder traversal.

3. Before exploring a node, check whether
   we have already collected k elements.

4. If list.size() >= k, return immediately.

5. Otherwise, visit the left subtree.

6. Add the current node's value.

7. Visit the right subtree.

8. Return list.get(k - 1).

--------------------------------------------------
WHY EARLY STOPPING WORKS
--------------------------------------------------

Inorder traversal visits BST nodes in sorted order.

We only need the first k values.

For example, if k = 3:

Inorder:

1 → 2 → 3 → 4 → 5 → 6 → 8

We only need:

1 → 2 → 3

After collecting these values, further traversal
is unnecessary.

--------------------------------------------------
STEP-BY-STEP LOGIC
--------------------------------------------------

BASE CASE:

if(root == null)

There is no node to visit.

Return.

EARLY STOPPING:

if(list.size() >= k)

We already collected k values.

Stop this recursive call.

LEFT:

helper(root.left, k, list);

Visit smaller values first.

CURRENT NODE:

list.add(root.val);

Add the current value after the left subtree.

RIGHT:

helper(root.right, k, list);

Visit larger values afterward.

MAIN METHOD:

Create an empty ArrayList.

Run helper.

Return list.get(k - 1).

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

After visiting 1:

List = [1]

After visiting 2:

List = [1, 2]

After visiting 3:

List = [1, 2, 3]

We have collected k = 3 elements.

Further recursive calls stop when they reach
the early stopping condition.

Return:

list.get(3 - 1)

list.get(2)

Answer = 3

--------------------------------------------------
IMPORTANT OBSERVATION
--------------------------------------------------

The early stopping condition is checked at
the beginning of a recursive call.

A parent may still add its own value after
the left subtree has collected k elements.

Therefore, the list may contain slightly
more than k values.

However, the first k values remain correct
because inorder traversal is sorted.

--------------------------------------------------
KEY OBSERVATIONS
--------------------------------------------------

1. Inorder traversal of BST produces sorted values.

2. We only need the first k values.

3. Early stopping avoids unnecessary traversal.

4. The kth smallest element is at index k - 1.

5. No sorting is required.

--------------------------------------------------
COMPLEXITY ANALYSIS
--------------------------------------------------

Time Complexity: O(h + k)

We visit the first k nodes in inorder order,
plus some additional nodes during recursion
unwinding.

Worst case: O(n)

Auxiliary Space: O(h + k)

Recursion stack: O(h)

List: O(k), with possible small overshoot
in this implementation.

Worst case: O(n)

--------------------------------------------------
ORIGINAL JAVA IMPLEMENTATION
--------------------------------------------------
*/

class Solution {
    public void helper(TreeNode root, int k, List<Integer>list){

        if(root == null)
            return;

        if(list.size()>=k)
            return;

        helper(root.left, k, list);
        list.add(root.val);
        helper(root.right, k, list);

    }
    public int kthSmallest(TreeNode root, int k) {
        List<Integer>list = new ArrayList<>();
        helper(root, k, list);

        return list.get(k-1);
    }
}