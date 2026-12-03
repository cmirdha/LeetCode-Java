
/*
Problem Name: Check Completeness of a Binary Tree
LeetCode Number: 958
Difficulty: Medium
Pattern: Binary Tree - BFS / Level Order Traversal

Approach:
1. Use a Queue to perform level-order traversal.
2. Insert the root into the queue.
3. Maintain a boolean variable foundgap, initially false.
4. Process nodes from the queue:
   - If the current node is null, mark foundgap = true.
   - If the current node is not null:
       a. If foundgap is already true, return false.
       b. Otherwise, add its left and right children
          to the queue, including null children.
5. If traversal finishes without finding an actual node
   after a null position, return true.

Key Observations:
- A complete binary tree has all levels filled except
  possibly the last level.
- The last level must be filled from left to right.
- Once a null position is encountered during BFS,
  no actual node should appear afterward.
- Null children must be inserted into the queue to
  identify missing positions.
- LinkedList allows null elements.

Complexity Analysis:
Time Complexity: O(n)
Auxiliary Space: O(n), due to the queue.

*/

class Solution {
    public boolean isCompleteTree(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);
        boolean foundgap = false;

        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            if(node == null){
                foundgap = true;
            }
            else{
                if(foundgap)
                    return false;
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }

        return true;

    }
}
