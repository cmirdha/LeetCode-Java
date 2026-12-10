
/*
Problem Name: Detect Cycle in an Undirected Graph
Platform: GeeksforGeeks
Difficulty: Medium
Pattern: Graph / DFS / Cycle Detection / Parent Tracking


Approach:

1. Create a boolean visited[] array to track visited vertices.

2. Initialize a boolean variable isCycle = false.

3. Traverse all vertices using a for loop.

4. For every unvisited vertex:
   - Start DFS from that vertex.
   - Pass -1 as the parent because the starting
     vertex does not have a parent.

5. Inside DFS:
   - Mark the current vertex as visited.
   - Get all neighbours of the current vertex.

6. For every neighbour:
   - If the neighbour is unvisited:
       Recursively call DFS(neighbour, current vertex).
   - If the neighbour is already visited and is not
     the parent:
       A cycle is detected.
       Set isCycle = true.

7. Continue exploring all connected components.

8. After DFS finishes:
   - If a cycle was found, return true.
   - Otherwise, return false.


Step-by-Step Logic:

1. Visited Array:

   boolean[] visited;

   This array tracks whether a vertex has already
   been visited during DFS.

   Initially, all values are false because Java
   initializes boolean arrays with false.

   Example:

   visited = [false, false, false, false]

2. isCycle Variable:

   boolean isCycle = false;

   This variable stores whether a cycle has been
   detected anywhere in the graph.

   Initially, no cycle has been detected.

3. DFS Function:

   DFS(adj, vertex, parent)

   Three parameters:

   - adj: Adjacency list representing the graph.
   - vertex: Current vertex being explored.
   - parent: Vertex from which we reached the
     current vertex.

   WHY DO WE NEED PARENT?

   Consider this undirected graph:

   0 ----- 1

   If we travel from vertex 0 to vertex 1,
   vertex 1 has vertex 0 as its parent.

   Since the graph is undirected, vertex 1 also
   has an edge back to vertex 0.

   When DFS sees vertex 0 again, we should NOT
   consider it a cycle because it is simply the
   edge through which we arrived.

   Therefore, we ignore the parent vertex.

4. Mark Current Vertex as Visited:

   visited[vertex] = true;

   Whenever DFS enters a vertex, mark it visited.

   This prevents repeatedly exploring the same
   vertex.

5. Get Neighbours:

   ArrayList<Integer> list = adj.get(vertex);

   This retrieves all neighbours connected to
   the current vertex.

   For example:

   adj.get(0) = [1, 2]

   This means vertex 0 is connected to vertices
   1 and 2.

6. Explore Every Neighbour:

   for(int i : list)

   We examine each neighbour of the current vertex.

   CASE 1: Neighbour is not visited.

   if(!visited[i])
       DFS(adj, i, vertex);

   The neighbour has not been explored yet.

   Therefore:
   - Recursively visit that neighbour.
   - Pass the current vertex as its parent.

   Example:

   DFS(adj, 0, -1)

   From vertex 0, we visit vertex 1:

   DFS(adj, 1, 0)

   Here:
   vertex = 1
   parent = 0

   CASE 2: Neighbour is already visited.

   else if(i != parent)

   The neighbour has already been visited.

   Now we check whether that neighbour is different
   from the current vertex's parent.

   If it is different, we have found a previously
   visited vertex through another edge.

   This indicates a cycle in an undirected graph.

   Therefore:

   isCycle = true;

7. Traverse All Components:

   for(int i = 0; i < adj.size(); i++)

   We check every vertex.

   WHY?

   A graph can contain multiple disconnected
   components.

   Starting DFS only from vertex 0 would not
   explore the other components.

   Therefore:

   if(!visited[i])
       DFS(adj, i, -1);

   Every unvisited vertex starts a new DFS.

   This ensures that every component is explored.

8. Return the Result:

   return isCycle;

   If any DFS detects a cycle, isCycle becomes true.

   Otherwise, it remains false.


Key Observations:

1. Parent Tracking:
   In an undirected graph, every edge exists in
   both directions.

   Therefore, we must ignore the parent edge while
   checking for cycles.

2. Visited Array:
   Prevents repeatedly visiting the same vertex.

3. Cycle Condition:

   If a neighbour is already visited AND that
   neighbour is not the parent, a cycle exists.

   Condition:

   visited[i] && i != parent

4. DFS Recursion:
   DFS explores one path as deeply as possible
   before returning to explore another neighbour.

5. Disconnected Graph:
   The outer for loop ensures that all connected
   components are checked.

6. One DFS Starting Point:
   Each DFS call from an unvisited vertex explores
   one complete connected component.

7. Parent = -1:
   The initial vertex has no parent, so we pass -1.

8. Undirected Graph:
   This parent-based cycle detection approach is
   specifically for undirected graphs.

9. Important Difference:
   In a directed graph, cycle detection requires
   a different approach, such as recursion-stack
   tracking or three-state DFS.


Walkthrough:

Input Graph:

0 ----- 1
|       |
|       |
3 ----- 2

Edges:

0 - 1
1 - 2
2 - 3
3 - 0

Adjacency List:

0 -> [1, 3]
1 -> [0, 2]
2 -> [1, 3]
3 -> [2, 0]


Initial State:

visited = [false, false, false, false]

isCycle = false


Step 1: i = 0

Vertex 0 is unvisited.

Start:

DFS(adj, 0, -1)

Mark vertex 0 as visited.

visited = [true, false, false, false]

Neighbours of vertex 0:

[1, 3]


Step 2: Explore Neighbour 1

Vertex 1 is unvisited.

Call:

DFS(adj, 1, 0)

Here:

vertex = 1
parent = 0

Mark vertex 1 as visited.

visited = [true, true, false, false]

Neighbours of vertex 1:

[0, 2]

Check neighbour 0:

- Already visited.
- But 0 is the parent of vertex 1.
- Therefore, ignore it.

Check neighbour 2:

- Not visited.
- Recursively call DFS.

DFS(adj, 2, 1)


Step 3: Explore Neighbour 2

Mark vertex 2 as visited.

visited = [true, true, true, false]

Neighbours of vertex 2:

[1, 3]

Check neighbour 1:

- Already visited.
- But 1 is the parent.
- Ignore it.

Check neighbour 3:

- Not visited.
- Recursively call DFS.

DFS(adj, 3, 2)


Step 4: Explore Neighbour 3

Mark vertex 3 as visited.

visited = [true, true, true, true]

Neighbours of vertex 3:

[2, 0]

Check neighbour 2:

- Already visited.
- But 2 is the parent.
- Ignore it.

Check neighbour 0:

- Already visited.
- 0 is NOT the parent of vertex 3.
- Therefore, a cycle is detected.

isCycle = true;


Step 5: Return from Recursive Calls

DFS for vertex 3 finishes.

Return to vertex 2.

DFS for vertex 2 finishes.

Return to vertex 1.

DFS for vertex 1 finishes.

Return to vertex 0.

DFS for vertex 0 finishes.

All vertices have now been visited.


Step 6: Outer Loop Continues

i = 1:
Already visited. Skip.

i = 2:
Already visited. Skip.

i = 3:
Already visited. Skip.


Final State:

visited = [true, true, true, true]

isCycle = true


Final Output:

true


Complexity Analysis:

Let:
V = Number of vertices
E = Number of edges

Time Complexity: O(V + E)

- The outer loop checks all V vertices.
- Every vertex is visited only once.
- Every adjacency-list entry is examined once.
- In an undirected graph, each edge appears twice
  in the adjacency list.

Therefore:

Time Complexity = O(V + E)


Auxiliary Space: O(V)

- Visited array requires O(V).
- Recursive DFS stack can require O(V) in the
  worst case.
- No additional graph representation is created.

Therefore:

Auxiliary Space = O(V)


Important Interview Points:

1. For undirected graph cycle detection using DFS,
   always track the parent.

2. A visited neighbour that is not the parent
   indicates a cycle.

3. Always consider disconnected components.

4. The outer loop ensures that every component
   is explored.

5. DFS explores connected components.

6. For directed graphs, parent tracking alone
   is not sufficient for cycle detection.
*/


// Original Implementation (Unchanged)

class Solution {

    boolean [] visited ;
    boolean isCycle = false;

    public void DFS(ArrayList<ArrayList<Integer>> adj, int vertex, int parent){

        visited[vertex] = true;

        ArrayList<Integer> list = adj.get(vertex);
        for(int i : list){
            if( !visited[i])
                DFS(adj, i, vertex);
            else if( i != parent)
                isCycle = true;

        }



    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        visited = new boolean[adj.size()];


        for (int i = 0; i < adj.size(); i++) {

            if (!visited[i]) {

                DFS(adj, i, -1);
            }
        }

        return isCycle;

    }
}
