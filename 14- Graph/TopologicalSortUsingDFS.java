
/*
Problem Name: Topological Sort
Problem: GeeksforGeeks - Topological Sort
Difficulty: Medium
Pattern: Graph + DFS + Stack

Approach:
Use Depth First Search (DFS) and a Stack to generate
a topological ordering of a Directed Acyclic Graph (DAG).

MAIN IDEA:

A topological sort is a linear ordering of vertices such that
for every directed edge:

u -> v

u must appear before v in the answer.

Think of completing tasks:

- Task A must be completed before Task B.
- Task B must be completed before Task C.

So the valid order is:

A -> B -> C

DFS helps us achieve this ordering.

We push a node into the stack ONLY AFTER processing
all its neighbours.

When we pop the stack, we get the topological order.

STEP-BY-STEP LOGIC:

1. Create a visited[] array.

   It keeps track of which vertices have already been explored.

2. Create a Stack<Integer>.

   It stores vertices in DFS finishing order.

3. Loop through every vertex.

   Why?

   The graph may contain disconnected components.
   We must explore every component.

4. If a vertex is not visited, call DFS(vertex).

5. Inside DFS:

   a. Mark the current vertex as visited.

      visited[vertex] = true;

   b. Visit all its neighbours.

      If a neighbour is not visited, recursively call DFS
      on that neighbour.

   c. After all neighbours have been processed:

      stack.push(vertex);

   IMPORTANT:
   We push the current vertex AFTER its neighbours,
   not before them.

6. After DFS finishes for every component:

   Pop all elements from the stack and add them to the answer.

7. Return the answer.

WHY DO WE PUSH AFTER VISITING ALL NEIGHBOURS?

Consider this graph:

    0 -> 1 -> 2

Start DFS from node 0.

DFS first visits:

0 -> 1 -> 2

Node 2 has no unvisited neighbour.

So node 2 is pushed first.

Then DFS returns to node 1.

Node 1 is pushed next.

Finally, DFS returns to node 0.

Node 0 is pushed last.

Stack insertion order:

2, 1, 0

Stack popping order:

0, 1, 2

Therefore, the topological ordering is:

0 -> 1 -> 2

This satisfies the directed edges:

0 comes before 1.
1 comes before 2.

KEY OBSERVATIONS:

1. visited[] prevents repeatedly exploring the same vertex.

2. A vertex is pushed only after all its neighbours
   have been processed.

3. The stack stores vertices in DFS finishing order.

4. Popping the stack reverses that finishing order.

5. We must start DFS from every unvisited vertex because
   the graph may have disconnected components.

6. Topological sorting is possible only for a DAG.

   If a directed cycle exists, no valid topological ordering
   is possible.

WALKTHROUGH:

Consider:

    0 ----> 1
    |       |
    v       v
    2 ----> 3

Edges:
0 -> 1
0 -> 2
1 -> 3
2 -> 3

Assume adjacency list order is:
0: [1, 2]
1: [3]
2: [3]
3: []

Initially:

visited = [F, F, F, F]
stack   = []

STEP 1: Start DFS(0).

visited = [T, F, F, F]

STEP 2: Visit neighbour 1.

visited = [T, T, F, F]

STEP 3: From 1, visit neighbour 3.

visited = [T, T, F, T]

Node 3 has no neighbours.

Push 3:

stack = [3]

STEP 4: Return to node 1.

All its neighbours are processed.

Push 1:

stack = [3, 1]

STEP 5: Return to node 0.

Next neighbour is 2.

Visit node 2:

visited = [T, T, T, T]

Node 2 has neighbour 3.

But node 3 is already visited, so we do not visit it again.

All neighbours of node 2 are processed.

Push 2:

stack = [3, 1, 2]

STEP 6: Return to node 0.

All its neighbours are processed.

Push 0:

stack = [3, 1, 2, 0]

STEP 7: Pop the stack.

Popping order:

0, 2, 1, 3

Final topological ordering:

[0, 2, 1, 3]

Check:

0 appears before 1.
0 appears before 2.
1 appears before 3.
2 appears before 3.

All directed edges satisfy the ordering.

NOTE:
Another valid topological ordering is possible.
Topological sort is not necessarily unique.

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of directed edges

Time Complexity: O(V + E)

- Every vertex is visited once.
- Every edge is examined once.
- Every vertex is pushed and popped once.

Total = O(V + E).

Auxiliary Space Complexity: O(V)

- visited[] takes O(V).
- Stack takes O(V).
- Recursive DFS call stack takes O(V) in the worst case.

Total auxiliary space = O(V).

IMPORTANT LIMITATION:

This implementation assumes the input graph is a DAG,
as guaranteed by the standard GFG Topological Sort problem.

It does not detect directed cycles.

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

// Original code

class Solution {

    boolean [] visited;
    Stack<Integer> stack = new Stack<>();

    public void DFS(ArrayList<ArrayList<Integer>> adj , int vertex){
        visited[vertex] = true;

        for(int i : adj.get(vertex)){
            if(!visited[i])
                DFS(adj,i);
        }
        stack.push(vertex);


    }
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> list = new ArrayList<>();
        visited = new boolean [adj.size()];

        for(int i = 0;i< adj.size();i++){
            if(!visited[i])
                DFS(adj,i);
        }
        int n = stack.size();
        for(int i =0;i<n;i++){
            list.add(stack.pop());
        }

        return list;

    }
}
