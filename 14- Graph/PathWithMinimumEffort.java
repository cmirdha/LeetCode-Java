
/*
Problem Name: Path With Minimum Effort
Problem: LeetCode 1631
Difficulty: Medium
Pattern: Graph + Dijkstra's Algorithm + Min-Heap
         (Minimax Path Problem)

APPROACH:

Use Dijkstra's Algorithm with a Min-Heap PriorityQueue.

However, this problem has a different relaxation formula
compared to normal Dijkstra.

In normal Dijkstra:
    newDistance = currentDistance + edgeWeight

In this problem:
    newEffort = max(currentEffort, edgeWeight)

Why?

Because we want to minimize the maximum height difference
between two consecutive cells along the entire path.

MAIN IDEA:

Imagine you are climbing a mountain.

You start at the top-left cell and want to reach
the bottom-right cell.

Every move has a difficulty:

    difficulty = absolute height difference
                 between current and next cell

For example:

    Current height = 4
    Next height    = 9

    Difference = |4 - 9| = 5

The effort of an entire path is determined by
its BIGGEST height difference.

Example:

Path A has differences:

    2, 5, 3, 4

Maximum difference = 5

Therefore:
    Effort of Path A = 5

Path B has differences:

    3, 3, 3, 3

Maximum difference = 3

Therefore:
    Effort of Path B = 3

Path B is better because its maximum effort is smaller.

IMPORTANT:
We are NOT minimizing the sum of all differences.

We are minimizing the maximum difference encountered
along the chosen path.

STEP-BY-STEP LOGIC:

STEP 1: GET ROWS AND COLUMNS

    int rows = heights.length;
    int cols = heights[0].length;

The grid contains:
- rows = number of rows
- cols = number of columns

Our starting cell is:

    (0, 0)

Our destination is:

    (rows - 1, cols - 1)

STEP 2: CREATE THE DISTANCE ARRAY

    int[][] dist = new int[rows][cols];

What does dist[r][c] represent?

It stores the minimum possible effort required
to reach cell (r, c) from the starting cell.

Initially, we do not know the effort required
to reach any cell.

Therefore:

    Arrays.fill(row, Integer.MAX_VALUE);

This means infinity.

STEP 3: INITIALIZE THE STARTING CELL

    dist[0][0] = 0;

Why?

We are already standing at the starting cell.

We do not need to move anywhere to reach it.

Therefore, its initial effort is 0.

STEP 4: CREATE A MIN-HEAP PRIORITY QUEUE

    PriorityQueue<State> pq =
        new PriorityQueue<>(
            (s1, s2) ->
                Integer.compare(s1.effort, s2.effort)
        );

Each State stores:

    effort
    row
    col

The PriorityQueue removes the State having
the smallest effort first.

Why?

We always want to explore the cell that can currently
be reached with the smallest effort.

STEP 5: INSERT THE STARTING CELL

    pq.offer(new State(0, 0, 0));

This represents:

    effort = 0
    row    = 0
    col    = 0

We start exploring from the top-left corner.

STEP 6: PROCESS THE PRIORITY QUEUE

    while (!pq.isEmpty())

As long as cells are available in the PriorityQueue,
continue exploring.

Remove the cell with the smallest effort:

    State s = pq.poll();

We get:

    s.effort
    s.row
    s.col

STEP 7: SKIP OUTDATED ENTRIES

    if (dist[s.row][s.col] < s.effort)
        continue;

IMPORTANT CONCEPT:

A cell can be inserted into the PriorityQueue
multiple times.

Why?

Because we might initially discover a path with
a higher effort and later discover a better path.

Example:

Suppose cell (1, 2) is initially reached with effort 8.

We insert:

    (8, 1, 2)

Later, another path reaches the same cell with effort 3.

We update:

    dist[1][2] = 3

And insert:

    (3, 1, 2)

Now the PriorityQueue contains both entries.

When (3, 1, 2) is processed, it is the better entry.

When (8, 1, 2) is eventually removed:

    dist[1][2] = 3
    s.effort   = 8

Since:

    3 < 8

The entry is outdated.

We skip it.

STEP 8: CHECK WHETHER WE REACHED THE DESTINATION

    if (s.row == rows - 1 && s.col == cols - 1)
        return s.effort;

If the destination is removed from the Min-Heap,
we can immediately return its effort.

WHY IS IT SAFE TO RETURN IMMEDIATELY?

Because the PriorityQueue always removes the cell
with the smallest currently known effort.

Dijkstra's greedy property guarantees that when a cell
is removed with its best distance, no alternative path
can later improve it.

Therefore, when the destination is removed,
its minimum possible effort has been found.

STEP 9: EXPLORE FOUR DIRECTIONS

We can move in four directions:

    Up
    Down
    Left
    Right

Direction arrays:

    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

For every direction:

    int r = s.row + x[i];
    int c = s.col + y[i];

Here:
- r = next row
- c = next column

STEP 10: CHECK WHETHER THE NEIGHBOUR IS VALID

    if (isValid(heights, r, c))

A valid neighbour must be inside the grid.

We cannot move outside the matrix.

STEP 11: CALCULATE THE HEIGHT DIFFERENCE

    int diff =
        Math.abs(heights[r][c] - heights[s.row][s.col]);

This calculates the effort required for the current move.

Example:

Current cell height = 4
Next cell height    = 9

    diff = |9 - 4| = 5

STEP 12: CALCULATE THE NEW EFFORT

    int neweffort = Math.max(s.effort, diff);

THIS IS THE MOST IMPORTANT LINE OF THE PROBLEM.

Why Math.max()?

Because the total effort of a path is its maximum
individual height difference.

Suppose the path so far has effort 4.

Now the next move has difference 7.

New effort:

    max(4, 7) = 7

The maximum difference has increased.

Another example:

Suppose the path so far has effort 7.

Now the next move has difference 3.

New effort:

    max(7, 3) = 7

The maximum difference remains 7.

Therefore:

    neweffort = max(currentEffort, currentStepDifference)

STEP 13: RELAX THE NEIGHBOUR

    if (dist[r][c] > neweffort)

Check whether the newly calculated effort is smaller
than the best effort previously found for this cell.

If yes:

    dist[r][c] = neweffort;

Update the best effort.

Then:

    pq.offer(new State(neweffort, r, c));

Insert the updated cell into the PriorityQueue.

This process is called EDGE RELAXATION.

STEP 14: RETURN THE ANSWER

If the PriorityQueue becomes empty without reaching
the destination, the method returns 0.

For this problem, every cell in a non-empty rectangular
grid is reachable from the starting cell.

Therefore, the destination will be reached.

KEY OBSERVATIONS:

1. What does dist[][] represent?

   The minimum possible effort required to reach
   each individual cell from (0, 0).

2. Why use a PriorityQueue?

   We want to process the cell with the smallest
   currently known effort first.

3. Why use Math.abs()?

   Height difference must always be non-negative.

   Example:

       |5 - 10| = 5
       |10 - 5| = 5

4. Why use Math.max() instead of addition?

   Because the problem minimizes the maximum edge
   difference, not the sum of edge differences.

5. Why can we return immediately when the destination
   is removed from the PriorityQueue?

   The Min-Heap guarantees that the smallest available
   effort is processed first.

6. Why don't we need a separate visited[][] array?

   We use dist[][] to track the best effort found so far.

   Outdated entries are skipped using:

       if (dist[s.row][s.col] < s.effort)
           continue;

7. What is the difference between LC 743 and LC 1631?

   LC 743 - Network Delay Time:

       newDistance = currentDistance + edgeWeight

       Goal: Minimize the SUM of edge weights.

   LC 1631 - Path With Minimum Effort:

       newEffort = max(currentEffort, edgeWeight)

       Goal: Minimize the MAXIMUM edge weight.

WALKTHROUGH:

Consider the example:

heights = [
    [1, 2, 2],
    [3, 8, 2],
    [5, 3, 5]
]

Starting cell:
    (0, 0) = 1

Destination:
    (2, 2) = 5

Initially:

dist = [
    [0,   MAX, MAX],
    [MAX, MAX, MAX],
    [MAX, MAX, MAX]
]

PriorityQueue:

    [(0, 0, 0)]

STEP 1: Remove (0, 0, 0).

Current cell:
    Position = (0, 0)
    Height   = 1
    Effort   = 0

Explore neighbours.

DOWN: (1, 0)

    Current height = 1
    Next height    = 3

    diff = |1 - 3| = 2

    newEffort = max(0, 2) = 2

Update:

    dist[1][0] = 2

RIGHT: (0, 1)

    Current height = 1
    Next height    = 2

    diff = |1 - 2| = 1

    newEffort = max(0, 1) = 1

Update:

    dist[0][1] = 1

PriorityQueue:

    [(1, 0, 1), (2, 1, 0)]

STEP 2: Remove (1, 0, 1).

Current cell:
    Position = (0, 1)
    Height   = 2
    Effort   = 1

Explore its neighbours.

RIGHT: (0, 2)

    diff = |2 - 2| = 0

    newEffort = max(1, 0) = 1

Update:

    dist[0][2] = 1

DOWN: (1, 1)

    diff = |2 - 8| = 6

    newEffort = max(1, 6) = 6

Update:

    dist[1][1] = 6

PriorityQueue:

    [(1, 0, 2), (2, 1, 0), (6, 1, 1)]

STEP 3: Remove (1, 0, 2).

Current cell:
    Position = (0, 2)
    Height   = 2
    Effort   = 1

Explore DOWN: (1, 2)

    diff = |2 - 2| = 0

    newEffort = max(1, 0) = 1

Update:

    dist[1][2] = 1

PriorityQueue:

    [(1, 1, 2), (2, 1, 0), (6, 1, 1)]

STEP 4: Remove (1, 1, 2).

Current cell:
    Position = (1, 2)
    Height   = 2
    Effort   = 1

Explore DOWN: (2, 2)

    diff = |2 - 5| = 3

    newEffort = max(1, 3) = 3

Update:

    dist[2][2] = 3

PriorityQueue:

    [(2, 1, 0), (3, 2, 2), (6, 1, 1)]

STEP 5: Remove (2, 1, 0).

Current cell:
    Position = (1, 0)
    Height   = 3
    Effort   = 2

Explore DOWN: (2, 0)

    diff = |3 - 5| = 2

    newEffort = max(2, 2) = 2

Update:

    dist[2][0] = 2

PriorityQueue:

    [(2, 2, 0), (3, 2, 2), (6, 1, 1)]

STEP 6: Remove (2, 2, 0).

Current cell:
    Position = (2, 0)
    Height   = 5
    Effort   = 2

Explore RIGHT: (2, 1)

    diff = |5 - 3| = 2

    newEffort = max(2, 2) = 2

Update:

    dist[2][1] = 2

PriorityQueue:

    [(2, 2, 1), (3, 2, 2), (6, 1, 1)]

STEP 7: Remove (2, 2, 1).

Current cell:
    Position = (2, 1)
    Height   = 3
    Effort   = 2

Explore RIGHT: (2, 2)

    diff = |3 - 5| = 2

    newEffort = max(2, 2) = 2

Previously:

    dist[2][2] = 3

Now:

    neweffort = 2

Since 2 < 3, update:

    dist[2][2] = 2

Insert:

    (2, 2, 2)

PriorityQueue:

    [(2, 2, 2), (3, 2, 2), (6, 1, 1)]

STEP 8: Remove (2, 2, 2).

This is the destination.

Position:
    (2, 2)

Effort:
    2

Return:

    2

FINAL ANSWER:

    2

One optimal path is:

    1 -> 3 -> 5 -> 3 -> 5

Height differences:

    2, 2, 2, 2

Maximum difference:

    2

Therefore, the minimum effort is 2.

COMPLEXITY ANALYSIS:

Let:
R = Number of rows
C = Number of columns

Time Complexity:

    O(R * C * log(R * C))

Explanation:

1. There are R * C cells.
2. Every cell has at most 4 neighbours.
3. Each cell can be inserted into the PriorityQueue
   when a better effort is discovered.
4. Each PriorityQueue operation takes
   O(log(R * C)).

Therefore:

    O(R * C * log(R * C))

Auxiliary Space Complexity:

    O(R * C)

Because:

1. dist[][] stores R * C values.
2. PriorityQueue can contain O(R * C) entries.
3. Recursive DFS is not used here.

IMPORTANT DIFFERENCE TO REMEMBER:

LC 743 - Network Delay Time:

    newDistance = currentDistance + edgeWeight

    Minimize SUM of edge weights.

LC 1631 - Path With Minimum Effort:

    newEffort = max(currentEffort, edgeWeight)

    Minimize MAXIMUM edge weight.

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

// Original code

class State {
    int effort;
    int row;
    int col;

    State(int effort, int row, int col) {
        this.effort = effort;
        this.row = row;
        this.col = col;
    }
}
class Solution {

    public boolean isValid(int[][] heights, int r, int c){
        if(r<0 || r>= heights.length || c<0 || c>= heights[r].length)
            return false;

        return true;
    }

    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        int [][] dist = new int[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }


        PriorityQueue<State> pq = new PriorityQueue<>((s1,s2)-> Integer.compare(s1.effort, s2.effort));
        dist[0][0] = 0;
        pq.offer(new State(0, 0, 0));
        int [] x = {-1, 1, 0, 0};
        int [] y = {0, 0, -1, 1};

        while(!pq.isEmpty()){
            State s = pq.poll();
            // for outdated
            if(dist[s.row][s.col]<s.effort)
                continue;

            // when the destination is reached
            if(s.row== rows-1 && s.col ==cols-1)
                return s.effort;

            for(int i =0;i<4; i++){
                int r = s.row+ x[i];
                int c = s.col+ y[i];

                // to check if the row and col is valid or not
                if(isValid(heights, r, c)){
                    int diff = Math.abs(heights[r][c]-heights[s.row][s.col]);
                    int neweffort = Math.max(s.effort,diff);
                    if(dist[r][c]>neweffort){
                        dist[r][c] = neweffort;
                        pq.offer(new State(neweffort,r,c));
                    }
                }
            }
        }
        return 0;

    }
}
