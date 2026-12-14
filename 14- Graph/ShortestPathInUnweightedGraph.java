
/*
Problem Name: Shortest Path in an Unweighted Graph
Problem: GeeksforGeeks - Shortest Path in an Unweighted Graph
Difficulty: Medium
Pattern: Graph + BFS + Distance Array

Approach:
Use Breadth First Search (BFS) to calculate the shortest
distance from the source vertex to the destination vertex.

MAIN IDEA:

In an unweighted graph, every edge has the same cost.

For example:

    0 ---- 1 ---- 2
    |             |
    3 ------------

Suppose we want the shortest distance from node 0 to node 2.

Possible paths:

Path 1:
0 -> 1 -> 2

Distance = 2

Path 2:
0 -> 3 -> 2

Distance = 2

Both paths have the same shortest distance.

BFS explores the graph level by level.

Level 0: Source node
Level 1: Nodes one edge away
Level 2: Nodes two edges away
Level 3: Nodes three edges away

Therefore, the first time we remove the destination
from the queue, its shortest distance is already known.

STEP-BY-STEP LOGIC:

1. Create a distance array:

       dist[]

   Initially, fill every position with -1.

   Why -1?

   -1 means that the vertex has not been visited yet
   and its distance is not known.

2. Set the source distance to 0:

       dist[src] = 0;

   Why 0?

   The distance from the source to itself is zero.

3. Add the source to the queue:

       q.offer(src);

   BFS starts from the source vertex.

4. Continue while the queue is not empty.

   Remove the front vertex:

       int i = q.poll();

5. Check whether the current vertex is the destination.

       if (i == dest)
           return dist[i];

   Because BFS explores vertices in increasing order
   of distance, this is the shortest distance.

6. Explore all neighbours of the current vertex.

   This is handled by addElement().

7. Inside addElement():

   For every neighbour:

       if (dist[i] == -1)

   This means the neighbour has not been visited yet.

   Calculate its distance:

       dist[i] = dist[node] + 1;

   Why +1?

   We are moving through exactly one additional edge.

   Then add the neighbour to the queue:

       q.offer(i);

8. If the queue becomes empty and the destination
   has not been found, return -1.

   This means the destination is unreachable.

KEY OBSERVATIONS:

1. Why BFS instead of DFS?

   DFS may explore a longer path before finding a shorter one.

   BFS explores all vertices at distance 1 before distance 2,
   all vertices at distance 2 before distance 3, and so on.

   Therefore, BFS guarantees the shortest path in an
   unweighted graph.

2. Why initialize dist[] with -1?

   We need to distinguish between:

   - A vertex that has not been visited.
   - A vertex whose shortest distance has been calculated.

   -1 represents an unvisited vertex.

3. Why does dist[] also work as visited[]?

   Once we assign a distance to a vertex, it is no longer -1.

   So we know that the vertex has already been discovered.

   We do not need a separate visited[] array.

4. Why mark a vertex when adding it to the queue?

   We assign its distance before enqueueing it.

   This prevents another vertex from enqueueing it again.

   It also ensures that the first assigned distance
   is the shortest distance.

5. Why can we return immediately when dest is removed
   from the queue?

   BFS processes vertices in non-decreasing order
   of their distance from the source.

   Therefore, when the destination is removed,
   no shorter path can be discovered later.

6. Why return -1?

   If BFS finishes without reaching the destination,
   there is no path between the two vertices.

WALKTHROUGH:

Consider this undirected graph:

        0
       / \
      1   2
      |   |
      3---4
       \ /
        5

Edges:
0 -> 1
0 -> 2
1 -> 3
2 -> 4
3 -> 4
3 -> 5
4 -> 5

Find the shortest distance from:

src  = 0
dest = 5

Initially:

dist  = [0, -1, -1, -1, -1, -1]
queue = [0]

STEP 1: Remove node 0.

Neighbours: 1, 2

Both are unvisited.

Distance of node 1:

dist[1] = dist[0] + 1
        = 0 + 1
        = 1

Distance of node 2:

dist[2] = dist[0] + 1
        = 1

Now:

dist  = [0, 1, 1, -1, -1, -1]
queue = [1, 2]

STEP 2: Remove node 1.

Neighbours: 0, 3

Node 0 is already visited.

Node 3 is unvisited.

dist[3] = dist[1] + 1
        = 1 + 1
        = 2

Now:

dist  = [0, 1, 1, 2, -1, -1]
queue = [2, 3]

STEP 3: Remove node 2.

Neighbours: 0, 4

Node 0 is already visited.

Node 4 is unvisited.

dist[4] = dist[2] + 1
        = 1 + 1
        = 2

Now:

dist  = [0, 1, 1, 2, 2, -1]
queue = [3, 4]

STEP 4: Remove node 3.

Neighbours: 1, 4, 5

Node 1 is already visited.
Node 4 is already visited.

Node 5 is unvisited.

dist[5] = dist[3] + 1
        = 2 + 1
        = 3

Add node 5 to the queue.

Now:

dist  = [0, 1, 1, 2, 2, 3]
queue = [4, 5]

STEP 5: Remove node 4.

Its neighbours are already visited.

No new vertices are added.

queue = [5]

STEP 6: Remove node 5.

Check:

5 == dest

TRUE!

Return:

dist[5] = 3

FINAL ANSWER: 3

Shortest paths include:

0 -> 1 -> 3 -> 5

or

0 -> 2 -> 4 -> 5

Both contain 3 edges.

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of edges

Time Complexity: O(V + E)

- Every vertex is added to the queue at most once.
- Every vertex is removed from the queue at most once.
- Every adjacency-list entry is examined once.

Total = O(V + E).

Auxiliary Space Complexity: O(V)

- dist[] takes O(V).
- Queue takes O(V) in the worst case.

Total auxiliary space = O(V).

IMPORTANT NOTE:

This approach works for unweighted graphs, where every
edge has equal cost.

For weighted graphs with different edge costs,
ordinary BFS does not necessarily give the shortest path.
Algorithms such as Dijkstra's are used for non-negative
edge weights.

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

class Solution {
    int [] dist ;
    Queue<Integer> q = new LinkedList<>();

    public void addElement(ArrayList<ArrayList<Integer>> adj, int node){
        for(int i : adj.get(node)){
            if(dist[i] ==-1){
                dist[i] = dist[node]+1;
                q.offer(i);
            }

        }
    }
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        dist = new int[adj.size()];

        Arrays.fill(dist,-1);

        dist[src]=0;

        q.offer(src);

        while(!q.isEmpty()){
            int i = q.poll();
            if(i == dest)
                return dist[i];

            addElement(adj,i);
        }


        return -1;
    }
}
