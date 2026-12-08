
/*
Problem Name: BFS of Graph
Difficulty: Easy
Pattern: Graph / BFS / Queue

Approach:
1. Create an ArrayList to store the BFS traversal.
2. Create a boolean visited array to track visited vertices.
3. Create a Queue to process vertices in FIFO order.
4. Insert vertex 0 into the Queue and mark it visited.
5. Continue while the Queue is not empty.
6. Remove the front vertex from the Queue.
7. Add the removed vertex to the result list.
8. Iterate through all neighbours of the current vertex.
9. If a neighbour is unvisited:
   - Mark it visited.
   - Insert it into the Queue.
10. Return the traversal list.

Step-by-Step Logic:
- Start BFS from vertex 0.
- Process the front element of the Queue.
- Visit all its unvisited neighbours.
- Add those neighbours to the back of the Queue.
- Continue processing vertices in FIFO order.
- Stop when the Queue becomes empty.

Key Observations:
- BFS stands for Breadth First Search.
- BFS explores the graph level by level.
- Queue follows FIFO (First In, First Out).
- Mark vertices visited when inserting them into the Queue.
- This prevents duplicate insertions and repeated processing.
- BFS finds shortest paths in an unweighted graph when
  used with a distance or parent array.
- This implementation visits only vertices reachable
  from vertex 0.

Walkthrough:
Adjacency List:
0 -> [1, 2]
1 -> [0, 3, 4]
2 -> [0, 5, 6]
3 -> [1]
4 -> [1]
5 -> [2]
6 -> [2]

Queue progression:
[0]
[1, 2]
[2, 3, 4]
[3, 4, 5, 6]
[4, 5, 6]
[5, 6]
[6]
[]

Final BFS Traversal:
[0, 1, 2, 3, 4, 5, 6]

Complexity Analysis:
Time Complexity: O(V + E)
- Every reachable vertex is processed once.
- Every adjacency-list entry is examined once.

Auxiliary Space: O(V)
- Visited array requires O(V).
- Queue requires O(V) in the worst case.
*/

class Solution {

    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {

        ArrayList<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[adj.size()];

        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {

            int node = q.poll();
            ans.add(node);

            for (Integer nbr : adj.get(node)) {

                if (!visited[nbr]) {
                    visited[nbr] = true;
                    q.offer(nbr);
                }
            }
        }

        return ans;
    }
}
