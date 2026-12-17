
/*
PROBLEM:
Swim in Rising Water

LEETCODE:
778

DIFFICULTY:
Hard

PATTERN:
Dijkstra's Algorithm + Min Heap
(Minimax Path Problem)


INTUITION:

Imagine that every cell in the grid has an elevation.

You start at the top-left cell and want to reach
the bottom-right cell.

You can move in four directions:
    - Up
    - Down
    - Left
    - Right

You can swim through a cell only when the water level
is at least equal to that cell's elevation.

For example:

    0   2
    1   3

To reach the destination (3), you must be able to
swim through every cell on your chosen path.

The path 0 -> 2 -> 3 requires water level 3.
The path 0 -> 1 -> 3 also requires water level 3.

Therefore, the answer is 3.

Our goal is to find a path whose maximum elevation
is as small as possible.


WHY DIJKSTRA'S ALGORITHM?

In normal Dijkstra:

    newDistance = currentDistance + edgeWeight

But here, we are not adding elevations.

Instead, the time required to reach a cell is determined
by the highest elevation encountered so far.

Therefore:

    newTime = Math.max(currentTime, grid[nr][nc]);

This is called a MINIMAX PATH problem.

We use a Min PriorityQueue so that we always process
the cell with the smallest required water level first.


STEP-BY-STEP LOGIC:

1. CREATE THE DISTANCE ARRAY

   int[][] dist = new int[rows][cols];

   dist[r][c] stores the minimum water level required
   to reach cell (r, c).

   Initially, we do not know the answer for any cell.

   Therefore, fill the array with Integer.MAX_VALUE.


2. INITIALIZE THE STARTING CELL

   dist[0][0] = grid[0][0];

   We are already standing on the starting cell.

   So the minimum water level required to reach it
   is its own elevation.

   Add the starting cell to the Min Heap:

       pq.offer(new State(dist[0][0], 0, 0));


3. PROCESS THE MIN HEAP

   Remove the cell having the smallest time.

       State s = pq.poll();

   This means we are exploring the cell that currently
   requires the lowest water level.


4. SKIP OUTDATED ENTRIES

       if(s.time > dist[s.row][s.col])
           continue;

   Sometimes a cell can be added to the PriorityQueue
   more than once.

   Example:

       First discovered time = 8
       Later discovered time = 5

   The PriorityQueue can still contain the old entry
   with time 8.

   But dist[row][col] now stores 5.

   Therefore, skip the outdated entry.

   IMPORTANT:
   We compare s.time > dist[row][col] because we want
   to ignore entries whose time is greater than the
   latest best-known time.


5. CHECK THE DESTINATION

       if(s.row == rows-1 && s.col == cols-1)
           return s.time;

   Because we use a Min Heap, the first time the
   destination is removed from the queue, its time
   is guaranteed to be optimal.

   Therefore, we can return immediately.


6. EXPLORE FOUR DIRECTIONS

   We use two arrays:

       int[] x = {-1, 1, 0, 0};
       int[] y = {0, 0, -1, 1};

   These represent:

       Up    = (-1, 0)
       Down  = ( 1, 0)
       Left  = ( 0,-1)
       Right = ( 0, 1)

   For every neighbour:

       int r = s.row + x[i];
       int c = s.col + y[i];

   First, check whether the neighbour is inside
   the grid using isValid().


7. CALCULATE THE NEW TIME

       int newtime = Math.max(s.time, grid[r][c]);

   This is the most important line.

   Think of it this way:

   Suppose the water level required to reach the
   current cell is 5.

   The next cell has elevation 8.

   We need water level 8 to enter that cell.

       newtime = max(5, 8) = 8

   Another example:

   Current time = 8
   Next cell elevation = 3

       newtime = max(8, 3) = 8

   We cannot reduce the water level requirement
   after reaching a higher elevation.

   Therefore, we always take the maximum.


8. RELAX THE NEIGHBOUR

       if(newtime < dist[r][c]) {

           dist[r][c] = newtime;

           pq.offer(new State(newtime, r, c));
       }

   If the newly calculated time is smaller than
   the previously known time, update the distance.

   Then insert the neighbour into the Min Heap.

   This ensures that we always keep the best-known
   water level required to reach each cell.


KEY OBSERVATIONS:

1. dist[r][c] does NOT store the elevation of the cell.

   It stores the minimum possible maximum elevation
   encountered on a path from the starting cell
   to that cell.

2. We use Math.max(), not addition.

3. We use a Min PriorityQueue because we want to
   process the smallest required water level first.

4. We can return immediately when the destination
   is removed from the PriorityQueue.

5. The starting cell must also be considered.

   That is why:

       dist[0][0] = grid[0][0];

   We cannot start with time 0 unless the starting
   elevation is also 0.


DRY RUN:

Input:

    grid = [
        [0, 2],
        [1, 3]
    ]

Initially:

    dist = [
        [0, INF],
        [INF, INF]
    ]

    PQ = [(0, 0, 0)]

STEP 1:

Remove (0, 0, 0).

Current cell elevation = 0.

Explore neighbours:

Right:
    grid[0][1] = 2

    newTime = max(0, 2) = 2

    dist[0][1] = 2

Down:
    grid[1][0] = 1

    newTime = max(0, 1) = 1

    dist[1][0] = 1

Now:

    dist = [
        [0, 2],
        [1, INF]
    ]

    PQ = [
        (1, 1, 0),
        (2, 0, 1)
    ]


STEP 2:

Remove (1, 1, 0).

This is the cell with the smallest time: 1.

Explore its neighbour (1, 1).

    grid[1][1] = 3

    newTime = max(1, 3) = 3

    dist[1][1] = 3

Now:

    dist = [
        [0, 2],
        [1, 3]
    ]

    PQ = [
        (2, 0, 1),
        (3, 1, 1)
    ]


STEP 3:

Remove (2, 0, 1).

Explore its neighbour (1, 1).

    newTime = max(2, 3) = 3

    Existing dist[1][1] = 3

    Since 3 is NOT smaller than 3,
    we do not update it.

    No new entry is inserted.


STEP 4:

Remove (3, 1, 1).

This is the destination.

Return:

    3


FINAL ANSWER:

    3


COMPLEXITY ANALYSIS:

Let:
    R = Number of rows
    C = Number of columns

TIME COMPLEXITY:

    O(R * C * log(R * C))

Why?

1. There are R * C cells.
2. Each cell has at most four neighbours.
3. Each successful relaxation can insert an entry
   into the PriorityQueue.
4. Heap insertion and removal take logarithmic time.

Therefore:

    O(R * C * log(R * C))


SPACE COMPLEXITY:

    O(R * C)

Why?

1. dist array stores R * C values.
2. PriorityQueue can contain O(R * C) entries.

Therefore:

    O(R * C)


ORIGINAL IMPLEMENTATION:
*/

class State{
    int time;
    int row;
    int col;
    State(int time, int row, int col){
        this.time = time;
        this.row= row;
        this.col = col;
    }

}
class Solution {
    public boolean isValid(int[][] heights, int r, int c){
        if(r<0 || r>= heights.length || c<0 || c>= heights[r].length)
            return false;

        return true;
    }
    public int swimInWater(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // intiate the dist array then put the value as the int max
        int[][] dist = new int[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dist[0][0] = grid[0][0];
        PriorityQueue<State> pq = new PriorityQueue<>((s1,s2)->Integer.compare(s1.time,s2.time));
        pq.offer(new State(dist[0][0], 0, 0));

        int [] x = {-1, 1, 0, 0};
        int [] y = {0, 0, -1, 1};

        while(!pq.isEmpty()){
            State s = pq.poll();
            // for outdated
            if(s.time>dist[s.row][s.col])
                continue;
            // if reached destination
            if(s.row == rows-1 && s.col == cols-1)
                return s.time;

            for(int i =0 ; i<4 ; i++){
                int r = s.row + x[i];
                int c = s.col + y[i];

                if(isValid(grid, r, c)){
                    int newtime = Math.max(s.time, grid[r][c]);
                    if(newtime < dist[r][c]){
                        dist[r][c] = newtime;
                        pq.offer( new State(newtime, r, c));
                    }
                }
            }
        }
        return -1;

    }
}
