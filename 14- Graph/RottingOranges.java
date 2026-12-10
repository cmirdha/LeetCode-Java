
/*
Problem Name: Rotting Oranges
LeetCode Number: 994
Difficulty: Medium
Pattern: Graph / BFS / Multi-Source BFS

Approach:
1. Create a variable m to store the number of rows
   and n to store the number of columns.

2. Initialize:
   - fresh = 0 to count fresh oranges.
   - minutes = 0 to track elapsed time.
   - Queue<pair> to store positions of rotten oranges.

3. Traverse the entire grid.
   - If grid[i][j] == 1, increment fresh.
   - If grid[i][j] == 2, add its position to the queue.

4. Start Multi-Source BFS while:
   - The queue is not empty.
   - Fresh oranges are still remaining.

5. At the beginning of each BFS level:
   - Store the current queue size in size.
   - This represents the rotten oranges that can spread
     rot during the current minute.

6. Process exactly size elements from the queue.

7. For every rotten orange:
   - Check its four neighbours: up, down, left and right.
   - Calculate the neighbouring coordinates using
     direction arrays.

8. Check whether the neighbouring position is valid
   and contains a fresh orange.

9. If the neighbour is fresh:
   - Change its value from 1 to 2.
   - Decrease fresh by 1.
   - Add its coordinates to the queue.

10. After processing the entire current BFS level:
    - Increment minutes.

11. Continue until the queue becomes empty or all
    fresh oranges become rotten.

12. After BFS:
    - If fresh > 0, return -1.
    - Otherwise, return minutes.


Step-by-Step Logic:

1. Pair Class:

   The pair class stores the coordinates of an orange.

   row = row index
   col = column index

   For example:
   new pair(1, 2)

   Represents the orange at row 1, column 2.

2. isValid():

   Checks whether a neighbouring position is inside
   the grid.

   Valid conditions:
   0 <= row < grid.length
   0 <= col < grid[0].length

   For example:
   If the current position is (0,0), moving up gives
   (-1,0), which is outside the grid.

   Therefore, isValid() returns false.

3. Initializing Variables:

   m = grid.length
   n = grid[0].length

   fresh = 0
   minutes = 0

   q = new LinkedList<>()

   fresh counts the remaining fresh oranges.
   minutes tracks the elapsed time.
   q stores the positions of rotten oranges.

4. Initial Grid Traversal:

   Traverse every cell.

   If grid[i][j] == 1:
       fresh++

   If grid[i][j] == 2:
       q.offer(new pair(i,j))

   All initially rotten oranges are inserted into
   the queue before BFS starts.

   WHY?

   Because all rotten oranges spread rot simultaneously.

   This is why we use Multi-Source BFS instead of
   starting BFS separately from every rotten orange.

5. Starting BFS:

   while(!q.isEmpty() && fresh > 0)

   Two conditions:

   - Queue must contain rotten oranges.
   - Fresh oranges must still remain.

   int size = q.size();

   This captures the number of oranges present in the
   queue at the beginning of the current BFS level.

   IMPORTANT:

   Newly rotten oranges are added to the queue while
   processing the current level.

   However, they must spread rot only during the
   NEXT minute.

   Therefore, we process exactly size elements.

6. Processing the Current Level:

   pair p = q.poll();

   poll() removes the front element from the queue.

   We retrieve its row and column coordinates and
   check its four neighbours.

7. Four Directions:

   int[] x = {-1, 1, 0, 0};
   int[] y = {0, 0, -1, 1};

   Direction mapping:

   Up    = (-1,  0)
   Down  = ( 1,  0)
   Left  = ( 0, -1)
   Right = ( 0,  1)

   For each direction:

   gr = p.row + x[i]
   gc = p.col + y[i]

   These calculate the neighbouring cell coordinates.

8. Converting Fresh Oranges:

   if(isValid(gr,gc,grid) && grid[gr][gc] == 1)

   First, check whether the position is valid.
   Then check whether the cell contains a fresh orange.

   If both conditions are true:

   grid[gr][gc] = 2;

   Make the fresh orange rotten.

   fresh--;

   Decrease the remaining fresh-orange count.

   q.add(new pair(gr,gc));

   Add the newly rotten orange to the queue so that
   it can spread rot during the next minute.

   IMPORTANT OBSERVATION:

   We change the grid value to 2 immediately when
   adding the orange to the queue.

   This prevents another rotten orange from adding
   the same cell to the queue again.

9. Incrementing Minutes:

   minutes++;

   This statement executes AFTER the entire current
   BFS level has been processed.

   One complete BFS level represents one minute.

   All oranges in the current level spread rot.
   Newly rotten oranges belong to the next level.

10. Returning the Result:

    if(fresh > 0)
        return -1;

    return minutes;

    If fresh oranges remain after BFS, they cannot
    be reached by any rotten orange.

    Otherwise, all fresh oranges became rotten and
    we return the total minutes taken.


Key Observations:

1. Multi-Source BFS:
   All initially rotten oranges are inserted into
   the queue before BFS begins.

2. Level-Order Traversal:
   Each BFS level represents one minute.

3. Queue Size:
   int size = q.size() ensures newly rotten oranges
   are not processed during the same minute.

4. Visited Mechanism:
   Changing grid[gr][gc] from 1 to 2 prevents
   revisiting the same fresh orange.

5. Fresh Counter:
   We don't need a separate visited array because
   the grid itself tracks which oranges have become
   rotten.

6. Four Directions:
   Only up, down, left and right are considered.
   Diagonal neighbours do not spread rot.

7. Unreachable Oranges:
   If the queue becomes empty while fresh > 0,
   return -1.

8. Early Termination:
   If fresh == 0, BFS stops even if rotten oranges
   remain in the queue.


Walkthrough:

Input:

grid = {
    {2, 1, 1},
    {1, 1, 0},
    {0, 1, 1}
};

Initial Grid:

2  1  1
1  1  0
0  1  1

Initial State:

Queue = [(0,0)]
fresh = 6
minutes = 0


Step 1: First BFS Level

Process (0,0).

Check its neighbours:

- Up: Invalid.
- Down: (1,0) -> Fresh.
- Left: Invalid.
- Right: (0,1) -> Fresh.

Both fresh oranges become rotten.

Queue = [(1,0), (0,1)]
fresh = 4
minutes = 1

Grid:

2  2  1
2  1  0
0  1  1


Step 2: Second BFS Level

At the beginning:

size = 2

Process (1,0):

- (0,0) -> Already rotten.
- (2,0) -> Empty.
- (1,1) -> Fresh, becomes rotten.

Process (0,1):

- (0,0) -> Already rotten.
- (0,2) -> Fresh, becomes rotten.
- (1,1) -> Already rotten.

Notice that (1,1) is not added twice because
its value was already changed to 2.

Queue = [(1,1), (0,2)]
fresh = 2
minutes = 2

Grid:

2  2  2
2  2  0
0  1  1


Step 3: Third BFS Level

At the beginning:

size = 2

Process (1,1):

- (0,1) -> Already rotten.
- (2,1) -> Fresh, becomes rotten.
- (1,0) -> Already rotten.
- (1,2) -> Empty.

Process (0,2):

- All valid neighbours are already rotten or empty.

Queue = [(2,1)]
fresh = 1
minutes = 3

Grid:

2  2  2
2  2  0
0  2  1


Step 4: Fourth BFS Level

Process (2,1):

- (1,1) -> Already rotten.
- (2,0) -> Empty.
- (2,2) -> Fresh, becomes rotten.

Queue = [(2,2)]
fresh = 0
minutes = 4

Grid:

2  2  2
2  2  0
0  2  2

Now fresh == 0.

The while loop stops.

Final Output:

4

All fresh oranges become rotten in 4 minutes.


Complexity Analysis:

Time Complexity: O(m * n)

- Initial traversal takes O(m * n).
- Every fresh orange is converted and enqueued
  at most once.
- Every orange checks four neighbouring cells.
- Therefore, total time complexity is O(m * n).

Auxiliary Space: O(m * n)

- The queue can store up to O(m * n) positions
  in the worst case.
- No separate visited array is required.


Important Interview Points:

1. Multiple starting points + simultaneous spreading
   = Multi-Source BFS.

2. Minimum time or minimum number of steps in an
   unweighted graph often suggests BFS.

3. Queue size separates one BFS level from the next.

4. Mark visited when adding an element to the queue,
   not when removing it, to prevent duplicates.

5. One BFS level represents one minute in this problem.
*/

// Original Implementation (Unchanged)

class pair{
    int row;
    int col;
    pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public boolean isValid( int row, int col, int[][] grid ){
        if(row <0 || row >= grid.length || col < 0 || col >= grid[0].length)
            return false;

        return true;
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int fresh =0;
        int minutes = 0;
        Queue<pair> q = new LinkedList<>();

        //1. Count fresh oranges.
        //2. Add all rotten oranges to the queue.
        for (int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(grid[i][j] == 1)
                    fresh++;
                if(grid[i][j] == 2)
                    q.offer(new pair(i,j));
            }
        }
        //3. Perform Multi-Source BFS.
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int j = 0;j<size; j++){
                pair p = q.poll();
                int [] x = {-1,1,0,0};
                int [] y = {0,0,-1,1};

                for(int i =0 ; i< 4;i++){
                    int gr = p.row+x[i];
                    int gc = p.col+y[i];
                    if(isValid(gr,gc,grid) && grid[gr][gc] == 1){
                        grid[gr][gc] =2;
                        fresh--;
                        q.add( new pair(gr,gc));
                    }
                }
            }
            minutes++;
        }

        if( fresh >0)
            return -1;

        return minutes;

    }
}
