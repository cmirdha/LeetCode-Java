
/*
Problem Name: Is Graph Bipartite?
Problem: LeetCode 785
Difficulty: Medium
Pattern: Graph + DFS + Two-Coloring

Approach:
Use DFS to color every vertex using two different colors.

We use:
    1  = First color
   -1  = Second color
    0  = Not colored yet

MAIN IDEA:

A graph is bipartite if we can divide all its vertices
into two groups such that no two adjacent vertices
belong to the same group.

Imagine two teams:

Team A = Color 1
Team B = Color -1

Every connected pair of vertices must belong to
opposite teams.

For every edge:

    u ---- v

If u belongs to Team A, v must belong to Team B.
If u belongs to Team B, v must belong to Team A.

If two adjacent vertices have the same color,
the graph is NOT bipartite.

STEP-BY-STEP LOGIC:

1. Create a color[] array.

   Initially, all values are 0.

   This means no vertex has been colored yet.

2. Loop through every vertex.

   Why?

   The graph may have disconnected components.
   We need to check every component.

3. If the current vertex has color 0:

   Start DFS from that vertex with color 1.

4. Inside DFS:

   a. Assign the current vertex its given color.

      color[vertex] = clr;

   b. Visit all its neighbours.

5. For every neighbour v, there are two cases.

   CASE 1: Neighbour is not colored.

   Condition:

       color[v] == 0

   We must give it the opposite color.

       DFS(graph, v, -clr)

   Why -clr?

       If current vertex has color 1:
           -1 is the opposite color.

       If current vertex has color -1:
           1 is the opposite color.

   If the recursive DFS returns false,
   the graph is not bipartite.

   CASE 2: Neighbour is already colored.

   Check:

       color[v] == clr

   If this is true, both adjacent vertices have
   the same color.

   Therefore, the graph is NOT bipartite.

6. If all neighbours are successfully colored
   with opposite colors, return true.

7. After checking every connected component,
   return true.

KEY OBSERVATIONS:

1. Why use 1, -1 and 0?

   1  -> First color
   -1 -> Second color
   0  -> Not visited / not colored

   This makes switching colors easy:

       Opposite color = -currentColor

2. Why do we use DFS?

   DFS explores one connected component completely.
   Whenever we move to a neighbour, we assign the
   opposite color.

3. Why check color[v] == clr?

   Because adjacent vertices must have different colors.

   If both colors are equal, the condition is violated.

4. Why do we start DFS from every uncolored vertex?

   Because a graph may have multiple disconnected components.

   Every component must be checked independently.

5. Why does an odd-length cycle make a graph
   non-bipartite?

   Consider a triangle:

       0
      / \
     1---2

   Assign:
       0 = 1
       1 = -1
       2 = 1

   But node 2 is also connected to node 0.

   Both have color 1.

   Therefore, we cannot color the triangle using
   only two colors without adjacent vertices
   having the same color.

WALKTHROUGH:

Consider this graph:

       0
      / \
     1   3
     |   |
     2---4

Edges:
0 -> 1
0 -> 3
1 -> 2
2 -> 4
3 -> 4

Assume the graph is represented as an undirected graph.

Initially:

color = [0, 0, 0, 0, 0]

STEP 1: Start DFS from node 0 with color 1.

color[0] = 1

color = [1, 0, 0, 0, 0]

STEP 2: Visit neighbour 1.

Node 1 is uncolored.

Assign opposite color:

color[1] = -1

color = [1, -1, 0, 0, 0]

STEP 3: From node 1, visit neighbour 2.

Node 2 is uncolored.

Assign opposite color:

color[2] = 1

color = [1, -1, 1, 0, 0]

STEP 4: From node 2, visit neighbour 4.

Node 4 is uncolored.

Assign opposite color:

color[4] = -1

color = [1, -1, 1, 0, -1]

STEP 5: From node 4, visit neighbour 3.

Node 3 is uncolored.

Assign opposite color:

color[3] = 1

color = [1, -1, 1, 1, -1]

STEP 6: Node 3 has neighbour 0.

Check:

color[3] = 1
color[0] = 1

Both have the same color!

This means the graph shown above is NOT bipartite.

To see a successful example, remove the edge between
nodes 0 and 3.

Then the coloring becomes:

Team 1: 0, 2, 3
Team 2: 1, 4

Every edge connects vertices from opposite teams.

Therefore, the modified graph is bipartite.

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of edges

Time Complexity: O(V + E)

- Every vertex is colored once.
- Every edge is examined during DFS.
- Therefore, total time is O(V + E).

Auxiliary Space Complexity: O(V)

- color[] takes O(V).
- Recursive DFS stack takes O(V) in the worst case.

Total auxiliary space = O(V).

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

class Solution {
    int[] color;

    public boolean DFS(int[][] graph, int vertex, int clr){
        color[vertex] = clr;

        for(int v : graph[vertex]){
            if(color[v]==0){
                if(!DFS(graph, v, -clr))
                    return false;
            }
            else if (color[v]== clr)
                return false;

        }
        return true;

    }

    public boolean isBipartite(int[][] graph) {
        color = new int[graph.length];

        for(int i =0;i<graph.length;i++){
            if(color[i]==0){
                if(!DFS(graph,i,1))
                    return false;
            }
        }

        return true;

    }
}
