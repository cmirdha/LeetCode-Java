
/*
Problem Name: Dijkstra's Algorithm
Problem: GeeksforGeeks - Implementing Dijkstra
Difficulty: Medium
Pattern: Graph + Greedy + PriorityQueue (Min-Heap)

Approach:
Use Dijkstra's Algorithm with a Min-Heap PriorityQueue
to find the shortest distance from a source vertex
to every other vertex.

MAIN IDEA:

Imagine you are travelling between different cities.

Every road has a different distance.

You want to find the shortest distance from your starting
city to every other city.

Instead of exploring vertices in normal order,
we always select the vertex having the smallest
currently known distance.

This is exactly what a Min-Heap PriorityQueue does.

The vertex with the minimum distance is processed first.

IMPORTANT:
Dijkstra's Algorithm works with non-negative edge weights.
It does not work correctly with negative edge weights.

STEP-BY-STEP LOGIC:

1. Create a distance array:

       int[] dist = new int[adj.size()];

   It stores the shortest known distance from the source
   to every vertex.

2. Initialize all distances to infinity:

       Arrays.fill(dist, Integer.MAX_VALUE);

   Why Integer.MAX_VALUE?

   Initially, we do not know how to reach any vertex.

   So we assume its distance is infinity.

3. Set the source distance to zero:

       dist[src] = 0;

   The distance from the source to itself is zero.

4. Create a Min-Heap PriorityQueue.

       PriorityQueue<pair> pq =
           new PriorityQueue<>(
               (a, b) -> Integer.compare(a.distance, b.distance)
           );

   Each pair contains:

       vertex
       distance

   The PriorityQueue sorts entries using distance.

   The smallest distance comes out first.

5. Insert the source into the PriorityQueue:

       pq.offer(new pair(src, 0));

6. Process vertices while the PriorityQueue is not empty.

       pair p = pq.poll();

   This removes the entry having the smallest distance.

7. Check whether the entry is outdated:

       if (p.distance > dist[p.vertex]) {
           continue;
       }

   WHY IS THIS NECESSARY?

   Java PriorityQueue does not automatically update
   an existing entry when we discover a shorter distance.

   Instead, we insert a new entry.

   This means the same vertex can exist multiple times
   in the PriorityQueue with different distances.

   Example:

       (1, 10)
       (1, 4)

   Suppose we first discover a distance of 10 to vertex 1.

   Later, we discover a shorter distance of 4.

   We insert (1, 4), but (1, 10) remains in the queue.

   When (1, 10) is eventually removed:

       p.distance = 10
       dist[1] = 4

   Since 10 > 4, this entry is outdated.

   So we skip it.

8. Explore every neighbour of the current vertex.

       for(ArrayList<Integer> sublist : adj.get(p.vertex))

   Every adjacency entry contains:

       sublist.get(0) -> Neighbour vertex
       sublist.get(1) -> Edge weight

   Extract them:

       int v = sublist.get(0);
       int d = sublist.get(1);

9. Calculate the new possible distance:

       int newdistance = p.distance + d;

   This means:

       Distance to current vertex
       +
       Weight of edge to neighbour

10. Check whether this distance is better:

       if (newdistance < dist[v])

   If it is smaller, we have found a shorter path.

   Update:

       dist[v] = newdistance;

   Insert the updated entry:

       pq.offer(new pair(v, newdistance));

11. Continue until the PriorityQueue becomes empty.

12. Convert dist[] into ArrayList<Integer> and return it.

KEY OBSERVATIONS:

1. Why use PriorityQueue instead of a normal Queue?

   A normal Queue follows FIFO order.

   But Dijkstra needs to process the vertex with
   the smallest distance first.

   A Min-Heap PriorityQueue provides this efficiently.

2. Why do we update dist[v] only when newdistance
   is smaller?

   Because we are interested in the shortest distance.

   If the new path is longer than the existing path,
   there is no reason to update it.

3. What is relaxation?

   Relaxation means checking whether travelling through
   the current vertex gives us a shorter distance
   to one of its neighbours.

   Formula:

       newDistance = dist[current] + edgeWeight

       if (newDistance < dist[neighbour]) {
           dist[neighbour] = newDistance;
       }

4. Why can a vertex be inserted multiple times?

   Because we may discover a shorter path to it later.

   Java PriorityQueue does not decrease the priority
   of an existing entry automatically.

   We insert the new distance and skip outdated entries
   when they are removed.

5. Why do we skip outdated entries?

   Processing an outdated distance could cause unnecessary
   work.

   The current best distance is already stored in dist[].

6. Why does Dijkstra require non-negative weights?

   Dijkstra relies on processing the smallest known
   distance first.

   Negative edge weights can later reduce a distance
   that was already processed.

   This breaks the greedy property.

WALKTHROUGH:

Consider this weighted undirected graph:

          4
      0 ------- 1
      |       / |
    1 |     2   | 1
      |   /     |
      2 ------- 3
          5

Edges:

0 -- 1 : 4
0 -- 2 : 1
2 -- 1 : 2
1 -- 3 : 1
2 -- 3 : 5

Source:

src = 0

We want the shortest distance from vertex 0
to every other vertex.

Initially:

dist = [0, INF, INF, INF]

PriorityQueue:

[(0, 0)]

Here each entry is:

(distance, vertex)

STEP 1: Remove (0, 0).

Current vertex = 0
Current distance = 0

Neighbours:

Vertex 1, weight 4
Vertex 2, weight 1

Relax edge 0 -> 1:

newDistance = 0 + 4 = 4

Since 4 < INF:

dist[1] = 4

Insert (4, 1).

Relax edge 0 -> 2:

newDistance = 0 + 1 = 1

Since 1 < INF:

dist[2] = 1

Insert (1, 2).

Now:

dist = [0, 4, 1, INF]

PriorityQueue:

[(1, 2), (4, 1)]

STEP 2: Remove (1, 2).

Why this vertex?

Because distance 1 is smaller than distance 4.

Current vertex = 2
Current distance = 1

Neighbours:

Vertex 0, weight 1
Vertex 1, weight 2
Vertex 3, weight 5

Relax edge 2 -> 0:

newDistance = 1 + 1 = 2

But dist[0] = 0.

2 is not smaller than 0.

No update.

Relax edge 2 -> 1:

newDistance = 1 + 2 = 3

But dist[1] = 4.

3 < 4, so update:

dist[1] = 3

Insert (3, 1).

Relax edge 2 -> 3:

newDistance = 1 + 5 = 6

Since 6 < INF:

dist[3] = 6

Insert (6, 3).

Now:

dist = [0, 3, 1, 6]

PriorityQueue:

[(3, 1), (4, 1), (6, 3)]

Notice something important:

Vertex 1 appears twice!

(4, 1) -> Old distance
(3, 1) -> New shortest distance

STEP 3: Remove (3, 1).

Current vertex = 1
Current distance = 3

Neighbours:

Vertex 0, weight 4
Vertex 2, weight 2
Vertex 3, weight 1

Relax edge 1 -> 0:

newDistance = 3 + 4 = 7

But dist[0] = 0.

No update.

Relax edge 1 -> 2:

newDistance = 3 + 2 = 5

But dist[2] = 1.

No update.

Relax edge 1 -> 3:

newDistance = 3 + 1 = 4

But dist[3] = 6.

4 < 6, so update:

dist[3] = 4

Insert (4, 3).

Now:

dist = [0, 3, 1, 4]

PriorityQueue:

[(4, 1), (6, 3), (4, 3)]

STEP 4: Remove (4, 1).

Check outdated entry:

p.distance = 4
dist[1] = 3

Since:

4 > 3

This entry is outdated.

Therefore:

continue;

We skip processing this vertex.

STEP 5: Remove (4, 3).

Current vertex = 3
Current distance = 4

All possible neighbours have already been reached
with equal or shorter distances.

No update is required.

STEP 6: Remove (6, 3).

Check outdated entry:

p.distance = 6
dist[3] = 4

Since:

6 > 4

This entry is outdated.

Skip it.

PriorityQueue is now empty.

FINAL DISTANCE ARRAY:

dist = [0, 3, 1, 4]

Meaning:

Distance from 0 to 0 = 0
Distance from 0 to 1 = 3
Distance from 0 to 2 = 1
Distance from 0 to 3 = 4

Shortest paths:

0 -> 0 = 0
0 -> 2 = 1
0 -> 2 -> 1 = 3
0 -> 2 -> 1 -> 3 = 4

COMPLEXITY ANALYSIS:

Let:
V = Number of vertices
E = Number of edges

Time Complexity: O((V + E) log V)

- Every vertex can generate PriorityQueue entries.
- Every edge can cause a relaxation and a queue insertion.
- Each PriorityQueue insertion/removal costs
  logarithmic time.

With lazy deletion, the PriorityQueue can contain
O(E) entries in the worst case.

A more precise bound is O((V + E) log E).
For a simple graph, this is commonly expressed as
O((V + E) log V).

Auxiliary Space Complexity: O(V + E)

- dist[] takes O(V).
- PriorityQueue can hold O(E) entries.
- Adjacency list is the input graph and is not counted
  as extra auxiliary space.

Total additional space = O(V + E).

IMPORTANT LIMITATIONS:

1. Dijkstra works only when all edge weights are non-negative.

2. Integer.MAX_VALUE is used as infinity in this code.

   If the GFG problem expects a specific unreachable-node
   value such as 1e9, use that value instead of
   Integer.MAX_VALUE.

3. With very large edge weights, integer addition can overflow.
   For general-purpose code, long distances are safer.

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

class pair{
    int vertex;
    int distance;

    pair( int vertex, int distance){
        this.vertex = vertex;
        this.distance = distance;
    }
}


class Solution {

    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        int [] dist = new int[adj.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<pair> pq =  new PriorityQueue<>((a, b) -> Integer.compare(a.distance, b.distance));

        pq.offer(new pair(src,0));

        while(!pq.isEmpty()){
            pair p = pq.poll();
            if (p.distance > dist[p.vertex]) {
                continue;
            }

            for(ArrayList<Integer> sublist : adj.get(p.vertex)){
                int v = sublist.get(0);
                int d = sublist.get(1);
                int newdistance = p.distance + d;
                if(newdistance < dist[v]){
                    dist[v] = newdistance;
                    pq.offer( new pair(v,newdistance));
                }

            }
        }
        ArrayList<Integer> result = new ArrayList<>();

        for (int d : dist) {
            result.add(d);
        }

        return result;


    }
}
