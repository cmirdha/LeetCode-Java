
/*
Problem Name: Convert Sorted Array to Binary Search Tree
LeetCode Number: 108
Difficulty: Easy
Pattern: Binary Tree / DFS / Recursion / Divide and Conquer

Approach:
1. Use recursion to construct a Binary Search Tree.
2. Find the middle index of the current array range.
3. Create a tree node using the middle element.
4. Recursively construct the left subtree using elements
   before the middle index.
5. Recursively construct the right subtree using elements
   after the middle index.
6. Return the current node after attaching both subtrees.

Step-by-Step Logic:
- The input array is already sorted.
- The middle element is selected as the root.
- Elements smaller than the middle belong to the left subtree.
- Elements greater than the middle belong to the right subtree.
- Repeat the same process for both subarrays.
- When left > right, the range is empty, so return null.

Key Observations:
- Choosing the middle element keeps the tree balanced.
- Every element becomes exactly one tree node.
- No HashMap or additional sorting is required.
- Java integer division chooses the lower middle index
  when the current range contains an even number of elements.
- The recursion divides the array into approximately
  equal halves.

Walkthrough:
Input: [-10, -3, 0, 5, 9]

1. Middle element is 0. Create root.
2. Left range [-10, -3]:
   - Middle element is -10.
   - Create -10 as the left child of 0.
   - Create -3 as the right child of -10.
3. Right range [5, 9]:
   - Middle element is 5.
   - Create 5 as the right child of 0.
   - Create 9 as the right child of 5.

Final Tree:
          0
         / \
      -10   5
        \    \
        -3    9

Complexity Analysis:
Time Complexity: O(n)
- Every array element is processed exactly once.

Auxiliary Space: O(log n)
- The array is divided into approximately equal halves.
- Recursion depth is O(log n) for a balanced tree.
*/

class Solution {

    public TreeNode helper(int[] nums, int left, int right) {
        if (left > right)
            return null;

        int mid = (left + right) / 2;

        TreeNode node = new TreeNode(nums[mid]);

        node.left = helper(nums, left, mid - 1);
        node.right = helper(nums, mid + 1, right);

        return node;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return helper(nums, 0, nums.length - 1);
    }
}
