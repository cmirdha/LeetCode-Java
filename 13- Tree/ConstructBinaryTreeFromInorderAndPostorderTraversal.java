
/*
Problem Name: Construct Binary Tree from Inorder and Postorder Traversal
LeetCode Number: 106
Difficulty: Medium
Pattern: Binary Tree / DFS / Recursion / HashMap

Approach:
1. Store every value's index from the inorder array
   in a HashMap for O(1) average lookup.

2. Initialize index to the last position of the postorder
   array because the last element represents the root.

3. Pick the current root using postorder[index--].

4. Find the root's position in inorder using the HashMap.

5. Everything to the right of the root in inorder belongs
   to the right subtree.

6. Everything to the left of the root in inorder belongs
   to the left subtree.

7. Build the right subtree first, followed by the left
   subtree.

8. Return the constructed root node.

Step-by-Step Logic:
- Postorder traversal is Left -> Right -> Root.
- Reading postorder backward gives Root -> Right -> Left.
- Therefore, we process the root first, then its right
  subtree, and finally its left subtree.
- The inorder array helps identify the boundaries of
  the left and right subtrees.
- When left > right, the range is empty, so return null.

Key Observations:
- The last unprocessed postorder element is the current root.
- HashMap avoids repeatedly searching the inorder array.
- index-- processes postorder from right to left.
- Right subtree must be constructed before left subtree.
- This solution assumes all node values are unique.

Walkthrough:
inorder   = [9, 3, 15, 20, 7]
postorder = [9, 15, 7, 20, 3]

1. Pick 3 as root.
2. Build its right subtree using [15, 20, 7].
3. Pick 20 as the right child.
4. Pick 7 as the right child of 20.
5. Pick 15 as the left child of 20.
6. Build the left subtree of 3 using [9].
7. Pick 9 as the left child of 3.

Final Tree:
        3
       / \
      9   20
         /  \
        15   7

Complexity Analysis:
Time Complexity: O(n)
- Building the HashMap takes O(n).
- Every node is processed exactly once.
- HashMap lookup takes O(1) average time.

Auxiliary Space: O(n)
- HashMap requires O(n) space.
- Recursion stack requires O(h) space.
- Overall auxiliary space is O(n).
*/

class Solution {

    int index;
    Map<Integer,Integer> map = new HashMap<>();

    public TreeNode helper(int[] postorder, int left, int right) {

        if(left > right)
            return null;

        int nodeval = postorder[index--];
        TreeNode node = new TreeNode(nodeval);
        int mid = map.get(nodeval);

        node.right = helper(postorder, mid + 1, right);
        node.left = helper(postorder, left, mid - 1);

        return node;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        index = inorder.length - 1;

        int i = 0;
        for(int j : inorder) {
            map.put(j, i++);
        }

        return helper(postorder, 0, inorder.length - 1);
    }
}
