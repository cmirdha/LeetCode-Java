
/*
Problem Name: Construct Binary Tree from Preorder and Inorder Traversal
LeetCode Number: 105
Difficulty: Medium
Pattern: Binary Tree - DFS / Recursion / HashMap

Approach:
1. Use a global index initialized to 0.
   It tracks the next element to process in preorder.

2. Create a HashMap to store:
   - Key: Node value.
   - Value: Index of that node in the inorder array.

3. Populate the HashMap by traversing the inorder array.
   This allows us to find the position of any node
   in O(1) average time.

4. Create a helper method that accepts:
   - preorder: Preorder traversal array.
   - left: Starting boundary of the current inorder section.
   - right: Ending boundary of the current inorder section.

5. If left > right, return null because there are no
   elements remaining in the current subtree.

6. Select the next root value from preorder:
   nodeval = preorder[index++]

7. Create a new TreeNode using nodeval.

8. Find the root's position in inorder:
   mid = map.get(nodeval)

9. Construct the left subtree recursively:
   node.left = helper(preorder, left, mid - 1)

   All inorder elements before mid belong to the left subtree.

10. Construct the right subtree recursively:
    node.right = helper(preorder, mid + 1, right)

    All inorder elements after mid belong to the right subtree.

11. Return the constructed node.

12. In the main method:
    - Populate the HashMap using inorder.
    - Call helper with boundaries 0 and inorder.length - 1.
    - Return the constructed root.

Key Observations:
- Preorder follows Root -> Left -> Right.
- The first element in preorder is always the root
  of the current subtree.
- Inorder follows Left -> Root -> Right.
- The root's position in inorder divides the left
  and right subtrees.
- The HashMap avoids repeatedly searching the inorder array.
- The global index moves forward as preorder elements
  are consumed.
- The left subtree must be constructed before the right
  subtree because preorder visits left before right.
- The base condition left > right represents an empty subtree.
- This approach assumes all node values are unique.
- No manual index decrement or backtracking is required.

Complexity Analysis:
Time Complexity: O(n), where n is the number of nodes.
Every node is processed once, with O(1) average
HashMap lookup per node.

Auxiliary Space: O(n), for the HashMap and recursion stack.
The recursion stack uses O(h) space, where h is
the height of the tree.

*/

class Solution {
    int index=0;
    Map<Integer,Integer> map = new HashMap<>();

    public TreeNode helper(int[] preorder , int left, int right){
        if(left>right)
            return null;

        int nodeval = preorder[index++];
        TreeNode node = new TreeNode(nodeval);
        int mid = map.get(nodeval);

        node.left = helper(preorder,left,mid-1);
        node.right= helper(preorder,mid+1,right);

        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        int i =0;

        for(int j: inorder ){
            map.put(j,i++);
        }
        return  helper( preorder , 0, inorder.length-1);

    }
}
