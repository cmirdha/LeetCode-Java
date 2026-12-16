
/*
Problem Name: Network Delay Time
Problem: LeetCode 743
Difficulty: Medium
Pattern: Graph + Dijkstra's Algorithm + PriorityQueue (Min-Heap)

Approach:
Use Dijkstra's Shortest Path Algorithm to find the minimum
time required to reach every node from the source node k.

The graph is:
- Directed
- Weighted
- All edge weights are non-negative

We use:
1. Adjacency List to represent the graph.
2. dist[] to store the shortest distance from source k.
3. Min-Heap PriorityQueue to process the closest node first.

MAIN IDEA:

Imagine a signal starting from node k.

The signal travels through directed edges.
Each edge has a different travel time.

Our goal is to find the minimum time required for the
signal to reach every node.

But the question asks:

How much time is needed until ALL nodes receive the signal?

Suppose the shortest distances are:

Node 1 -> 2
Node 2 -> 0
Node 3 -> 1
Node 4 -> 2

The signal reaches:
- Node 2 immediately.
- Node 3 after 1 unit.
- Node 1 and Node 4 after 2 units.

Therefore, the total network delay is:

Maximum shortest distance = 2.

IMPORTANT:
We are NOT finding the longest path in the graph.

We are finding the shortest distance to every node,
then taking the maximum among those shortest distances.

STEP-BY-STEP LOGIC:

STEP 1: CREATE THE ADJACENCY LIST

ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

We use an adjacency list to store the graph.

Each edge is represented as:

    [destination, weight]

For example:

times = [
    [2, 1, 1],
    [2, 3, 1],
    [3, 4, 1]
]

This means:

    2 -> 1 (weight 1)
    2 -> 3 (weight 1)
    3 -> 4 (weight 1)

We create n + 1 lists because nodes are numbered
from 1 to n.

For every edge:

    adj.get(arr[0]).add(new int[]{arr[1], arr[2]});

Here:
- arr[0] = source
- arr[1] = destination
- arr[2] = edge weight

STEP 2: INITIALIZE THE DISTANCE ARRAY

    int[] dist = new int[n + 1];

Fill every position with:

    Integer.MAX_VALUE

Why?

Initially, we do not know how to reach any node.

So we consider their distances infinity.

Then:

    dist[k] = 0;

Why?

Because k is the starting node.

The distance from the source node to itself is always 0.

Example:

n = 4
k = 2

Initially:

dist = [MAX, MAX, 0, MAX, MAX]

Index 0 is unused because nodes start from 1.

STEP 3: CREATE A MIN-HEAP PRIORITY QUEUE

    PriorityQueue<pair> pq =
        new PriorityQueue<>(
            (p1, p2) ->
                Integer.compare(p1.distance, p2.distance)
        );

The PriorityQueue always removes the pair having
the smallest distance first.

Each pair stores:

    vertex
    distance

For example:

    (2, 0)
    (3, 1)
    (1, 2)

The pair with the smallest distance is removed first.

Why do we need a Min-Heap?

Dijkstra's algorithm should process the currently
closest reachable node first.

STEP 4: INSERT THE SOURCE NODE

    pq.offer(new pair(k, 0));

We insert the starting node with distance 0.

Example:

k = 2

PriorityQueue:

    [(2, 0)]

STEP 5: PROCESS THE PRIORITY QUEUE

    while (!pq.isEmpty())

As long as the PriorityQueue contains elements,
continue processing.

First:

    pair p = pq.poll();

Remove the pair with the minimum distance.

We get:
- p.vertex = current node
- p.distance = distance associated with that entry

STEP 6: SKIP OUTDATED ENTRIES

    if (dist[p.vertex] < p.distance)
        continue;

IMPORTANT CONCEPT:

The same vertex can be inserted into the PriorityQueue
multiple times.

Why?

Because we may initially discover a longer path,
then later discover a shorter path.

Example:

Suppose node 3 is initially reached with distance 10.

We insert:

    (3, 10)

Later, another path reaches node 3 with distance 5.

We update:

    dist[3] = 5

And insert:

    (3, 5)

Now the PriorityQueue contains:

    (3, 5)
    (3, 10)

When (3, 5) is processed, it is the useful entry.

Later, when (3, 10) is removed:

    dist[3] = 5
    p.distance = 10

Since:

    5 < 10

This entry is outdated.

We skip it because we already know a shorter distance.

STEP 7: EXPLORE ALL NEIGHBOURS

    for (int[] arr : adj.get(p.vertex))

Get every outgoing edge from the current vertex.

For each edge:

    int v = arr[0];
    int d = arr[1];

Here:
- v = neighbouring vertex
- d = edge weight

Calculate the new possible distance:

    int newdistance = dist[p.vertex] + d;

This means:

Distance from source to current node
+
Weight of the edge to the neighbour.

STEP 8: RELAX THE EDGE

    if (dist[v] > newdistance)

Check whether the newly calculated distance is
smaller than the previously known distance.

If yes:

    dist[v] = newdistance;

Update the shortest distance.

Then:

    pq.offer(new pair(v, newdistance));

Insert the updated distance into the PriorityQueue
so that this node can be processed later.

This process is called EDGE RELAXATION.

STEP 9: FIND THE NETWORK DELAY

After the PriorityQueue becomes empty,
we have calculated the shortest distances from k
to every reachable node.

Now traverse dist[] from index 1 to n.

Why start from 1?

Because the problem numbers nodes from 1 to n.
Index 0 is unused.

Check:

    if (dist[i] == Integer.MAX_VALUE)
        return -1;

If any node still has infinity as its distance,
it means the signal cannot reach that node.

Therefore, return -1.

Otherwise:

    maxTime = Math.max(maxTime, dist[i]);

Find the maximum shortest distance.

This is the time required for every node to receive
the signal.

Finally:

    return maxTime;

KEY OBSERVATIONS:

1. Why use Dijkstra instead of normal BFS?

   Normal BFS finds shortest paths when all edges
   have equal weight.

   Here, edge weights can be different.

   Therefore, we need Dijkstra's algorithm.

2. Why use a Min-Heap?

   We want to process the node with the smallest
   currently known distance first.

3. Why can a node be inserted multiple times?

   Because a shorter path may be discovered later.

4. Why do we skip outdated entries?

   Processing an older, longer distance is unnecessary
   when a shorter distance has already been found.

5. Why return the maximum distance?

   The question asks when ALL nodes receive the signal.

   The last node to receive it determines the total delay.

6. Why return -1?

   If even one node cannot be reached from k,
   the signal cannot reach the entire network.

7. Why does Dijkstra work here?

   All edge weights are non-negative.
   This is an important requirement for Dijkstra's algorithm.

WALKTHROUGH:

Consider:

times = [
    [2, 1, 1],
    [2, 3, 1],
    [3, 4, 1]
]

n = 4
k = 2

Graph:

       1
      ^
     / 1
    /
   2 -----> 3 -----> 4
       1       1

Starting node = 2

Initially:

dist = [MAX, MAX, 0, MAX, MAX]

PriorityQueue:

[(2, 0)]

STEP 1: Remove (2, 0).

Current vertex = 2
Current distance = 0

Neighbours of node 2:

2 -> 1, weight 1
2 -> 3, weight 1

Calculate:

newDistance to node 1 = 0 + 1 = 1
newDistance to node 3 = 0 + 1 = 1

Update:

dist = [MAX, 1, 0, 1, MAX]

Insert into PriorityQueue:

[(1, 1), (3, 1)]

STEP 2: Remove (1, 1).

Node 1 has no outgoing edges.

No distance updates.

PriorityQueue:

[(3, 1)]

STEP 3: Remove (3, 1).

Current vertex = 3
Current distance = 1

Neighbour:

3 -> 4, weight 1

Calculate:

newDistance = 1 + 1 = 2

Update:

dist = [MAX, 1, 0, 1, 2]

Insert:

[(4, 2)]

STEP 4: Remove (4, 2).

Node 4 has no outgoing edges.

PriorityQueue becomes empty.

Dijkstra is complete.

FINAL DISTANCE ARRAY:

Node 1 -> 1
Node 2 -> 0
Node 3 -> 1
Node 4 -> 2

Find maximum:

max(1, 0, 1, 2) = 2

FINAL ANSWER:

2

All nodes receive the signal within 2 time units.

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of directed edges

Time Complexity: O((V + E) log V)

1. Creating the adjacency list takes O(V + E).

2. Each vertex can have its distance updated multiple times.
   With a lazy PriorityQueue implementation, there can be
   up to O(E) queue insertions.

3. Each PriorityQueue insertion/removal takes
   O(log V) in the usual simple-graph analysis.

Overall:

    O((V + E) log V)

Space Complexity: O(V + E)

1. Adjacency list takes O(V + E).
2. Distance array takes O(V).
3. PriorityQueue can store O(E) entries.

Overall:

    O(V + E)

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

// Original code

class pair{
    int vertex;
    int distance;
    pair(int vertex, int distance){
        this.vertex = vertex;
        this.distance = distance;
    }
}
class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] arr : times) {
            adj.get(arr[0]).add(new int[]{arr[1],arr[2]});
        }
        //{ {}, {}, { {1,1}, {3,1} }, {{4,1}}, {} }

        PriorityQueue<pair> pq = new PriorityQueue<>((p1,p2)->Integer.compare(p1.distance,p2.distance));

        pq.offer(new pair(k, 0));

        while(!pq.isEmpty()){
            pair p = pq.poll();

            if (dist[p.vertex] < p.distance)
                continue;

            for(int[] arr :adj.get(p.vertex)){
                int v = arr[0];
                int d = arr[1];
                int newdistance = dist[p.vertex]+d;
                if(dist[v]> newdistance){
                    dist[v] = newdistance;
                    pq.offer(new pair (v, newdistance));
                }
            }
        }
        int maxTime = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;

            maxTime = Math.max(maxTime, dist[i]);
        }

        return maxTime;
    }
}
