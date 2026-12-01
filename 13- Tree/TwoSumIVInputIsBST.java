/*
Problem Name: Two Sum IV - Input is a BST
LeetCode Number: 653
Difficulty: Easy

Pattern:
Binary Tree DFS + HashSet

Approach:
Recursive DFS + Complement Search

--------------------------------------------------
PROBLEM UNDERSTANDING
--------------------------------------------------

We are given a Binary Search Tree and a target k.

We need to determine whether two different nodes
exist whose values add up to k.

If such a pair exists, return true.

Otherwise, return false.

--------------------------------------------------
APPROACH
--------------------------------------------------

Use a HashSet to store values of previously
visited nodes.

At every node:

1. Calculate the complement:

   complement = k - node.val

2. Check whether the complement already exists
   in the HashSet.

3. If it exists, we found two nodes whose sum
   equals k. Return true.

4. If it doesn't exist, add the current node's
   value to the HashSet.

5. Recursively search the left subtree.

6. Recursively search the right subtree.

7. If either subtree returns true, return true.

--------------------------------------------------
WHY HASHSET?
--------------------------------------------------

Suppose:

k = 9

Current node value = 2

We need:

9 - 2 = 7

If 7 already exists in the HashSet:

7 + 2 = 9

Therefore, a valid pair exists.

HashSet allows us to search for the complement
in O(1) average time.

--------------------------------------------------
WHY CHECK BEFORE ADDING?
--------------------------------------------------

We need two different nodes.

If we add the current value before checking,
we could accidentally use the same node twice.

Example:

node.val = 5
k = 10

If 5 is added before checking for 5,
we could incorrectly match the node with itself.

Therefore:

1. Check complement first.
2. Add current value afterward.

--------------------------------------------------
DRY RUN
--------------------------------------------------

Tree:

          5
        /   \
       3     6
      / \     \
     2   4     7

Target:

k = 9

Initially:

set = {}

Node 5:

Complement = 9 - 5 = 4

4 is not present.

Add 5.

set = {5}

Node 3:

Complement = 9 - 3 = 6

6 is not present.

Add 3.

set = {5, 3}

Node 2:

Complement = 9 - 2 = 7

7 is not present.

Add 2.

set = {5, 3, 2}

Node 4:

Complement = 9 - 4 = 5

5 exists in the set.

Therefore:

4 + 5 = 9

Return true.

--------------------------------------------------
KEY OBSERVATIONS
--------------------------------------------------

1. The same HashSet is shared by every recursive
   call.

2. Values visited in one subtree can be used
   to form a pair with values in another subtree.

3. Check the complement before inserting the
   current value.

4. We only need to find one valid pair.

5. The BST property is not necessary for this
   HashSet approach. It works for any binary tree.

6. The traversal is DFS.

--------------------------------------------------
COMPLEXITY ANALYSIS
--------------------------------------------------

Time Complexity: O(n)

Each node is visited at most once.

HashSet contains() and add() take O(1)
average time.

Space Complexity: O(n)

HashSet may store up to n values.

Recursive stack requires O(h) space.

--------------------------------------------------
ORIGINAL JAVA IMPLEMENTATION
--------------------------------------------------
*/

class Solution {
    public boolean helper(TreeNode root, int k, Set<Integer> set){

        TreeNode node = root;

        if(node == null)
            return false;

        if(set.contains(k-node.val))
            return true;

        set.add(node.val);

        boolean left = helper(node.left,k,set);
        boolean right = helper(node.right,k,set);

        return left || right;

    }

    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> set = new HashSet<>();

        return helper( root, k, set);
    }
}