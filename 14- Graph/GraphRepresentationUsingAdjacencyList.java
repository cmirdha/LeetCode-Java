
/*
Problem Name: Graph Representation Using Adjacency List
Difficulty: Easy
Pattern: Graph / Adjacency List

Approach:
1. Create an ArrayList of ArrayLists.
2. Initialize an empty neighbour list for every vertex.
3. Iterate through the given edges array.
4. Extract the two endpoints of each edge.
5. Add the second vertex to the first vertex's neighbour list.
6. Add the first vertex to the second vertex's neighbour list.
7. Return the adjacency list.

Step-by-Step Logic:
- Every vertex gets its own ArrayList.
- Each edge represents a connection between two vertices.
- Since the graph is undirected, every connection is stored
  in both directions.
- For an edge {u, v}, add v to u's list and u to v's list.

Key Observations:
- Adjacency lists store the neighbours of each vertex.
- An undirected edge is stored twice.
- Duplicate edges are retained unless explicitly checked.
- This representation is space-efficient for sparse graphs.

Walkthrough:
V = 5
edges = {
    {0, 1},
    {0, 2},
    {1, 3},
    {1, 4},
    {2, 4}
}

Final Adjacency List:
[
    [1, 2],
    [0, 3, 4],
    [0, 4],
    [1],
    [1, 2]
]

Complexity Analysis:
Time Complexity: O(V + E)
- Initializing V adjacency lists takes O(V).
- Processing E edges takes O(E).

Auxiliary Space: O(V + E)
- V lists are created.
- Each undirected edge contributes two entries.
*/

class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {

        //List<HashSet<Integer>> sets = new ArrayList<>();
        ArrayList<ArrayList<Integer>> List = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            List.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++) {
            int[] edge = edges[i];

            int edge1 = edge[0];
            int edge2 = edge[1];

            //if(!List.get(edge1).contains(edge2))
            List.get(edge1).add(edge2);
            //if(!List.get(edge2).contains(edge1))
            List.get(edge2).add(edge1);
        }

        return List;
    }
}
