
/*
Problem Name: Detect Cycle in a Directed Graph
Problem: GeeksforGeeks - Detect Cycle in a Directed Graph
Difficulty: Medium
Pattern: Graph + DFS + Recursion Stack

Approach:
Use DFS along with two boolean arrays:

1. visited[]
   - Tells us whether a node has ever been visited.
   - Once a node is visited, it remains true.

2. pathvisited[]
   - Tells us whether a node is currently present in the
     active DFS recursion path.
   - It becomes true when we enter a node.
   - It becomes false when we finish exploring that node.

MAIN IDEA:

In a directed graph, a cycle exists if we encounter a node
that is already present in our current DFS recursion path.

Imagine walking through a graph:

0 -> 1 -> 2 -> 3

While DFS is running, all these nodes are part of the
current recursion path.

Now suppose node 3 has an edge back to node 1:

0 -> 1 -> 2 -> 3
     ^           |
     |___________|

Node 1 is already in the current DFS path.

This means we can travel from node 1 to node 2, then node 3,
and finally return to node 1.

Therefore, a cycle exists.

STEP-BY-STEP LOGIC:

1. Create two boolean arrays:
   - visited[]
   - pathvisited[]

2. Start DFS from every unvisited vertex.

   Why every vertex?

   Because the graph might be disconnected.
   A cycle can exist in a component that is not connected
   to vertex 0.

3. Whenever DFS enters a vertex:

   visited[vertex] = true;
   pathvisited[vertex] = true;

4. Explore every neighbour of the current vertex.

   CASE 1: Neighbour is not visited.

   - Call DFS on that neighbour.
   - Explore its neighbours recursively.

   CASE 2: Neighbour is already visited AND is present
           in the current DFS path.

   - A cycle exists.
   - Set isCycle = true.

5. After exploring all neighbours of a vertex:

   pathvisited[vertex] = false;

   Why?

   Because we have finished exploring this vertex.
   It is no longer part of the active recursion path.

   IMPORTANT:
   We do NOT set visited[vertex] to false.
   The node has already been explored.

KEY OBSERVATIONS:

1. visited[] and pathvisited[] have different purposes.

   visited[]:
   Has this node ever been visited?

   pathvisited[]:
   Is this node currently part of the active DFS path?

2. Why is visited[] alone not enough?

   Consider:

   0 -> 1 -> 2

   Later, another node may point to node 2.

   Node 2 is already visited, but that does not automatically
   mean a cycle exists.

   We need to check whether node 2 is still in the current
   recursion path.

3. Why do we remove nodes from pathvisited[]?

   Because a completed DFS branch is no longer part of the
   active path.

   A node visited in an earlier completed branch does not
   automatically indicate a cycle.

4. Why do we check every component?

   The graph may contain multiple disconnected components.
   We must check all of them to detect a cycle anywhere.

WALKTHROUGH:

Consider this directed graph:

    0
    |
    v
    1
    |
    v
    2
   / \
  v   v
  3   4
  |
  v
  1

Adjacency list:

0 -> 1
1 -> 2
2 -> 3, 4
3 -> 1
4 -> NULL

Start DFS from vertex 0.

Initially:

visited     = [F, F, F, F, F]
pathvisited = [F, F, F, F, F]

STEP 1: Visit node 0.

visited     = [T, F, F, F, F]
pathvisited = [T, F, F, F, F]

STEP 2: From 0, visit node 1.

visited     = [T, T, F, F, F]
pathvisited = [T, T, F, F, F]

STEP 3: From 1, visit node 2.

visited     = [T, T, T, F, F]
pathvisited = [T, T, T, F, F]

STEP 4: From 2, visit node 3.

visited     = [T, T, T, T, F]
pathvisited = [T, T, T, T, F]

STEP 5: Node 3 has an edge to node 1.

Check:

visited[1] = true
pathvisited[1] = true

Node 1 is already part of our current DFS path.

Therefore:

isCycle = true

We have detected a cycle:

1 -> 2 -> 3 -> 1

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of edges

Time Complexity: O(V + E)

- Every vertex is visited at most once.
- Every directed edge is examined once.
- Therefore, total time is O(V + E).

Auxiliary Space Complexity: O(V)

- visited[] takes O(V).
- pathvisited[] takes O(V).
- Recursive DFS stack takes O(V) in the worst case.

Total auxiliary space = O(V).

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

class Solution {
    boolean[] visited ;
    boolean[] pathvisited;
    boolean isCycle= false;

    public void DFS(ArrayList<ArrayList<Integer>> adj, int vertex){
        visited[vertex] = true;
        pathvisited[vertex] = true;

        for(int i :adj.get(vertex)){
            if(!visited[i]){
                DFS(adj,i);
            }

            if(pathvisited[i]){
                isCycle = true;
                return;
            }

        }
        pathvisited[vertex]= false;

    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        visited = new boolean[adj.size()];
        pathvisited = new boolean[adj.size()];

        for(int i =0; i < adj.size(); i++){
            if( !visited[i])
                DFS(adj,i);
        }

        return isCycle;



    }
}
