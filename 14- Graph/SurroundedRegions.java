
/*
Problem Name: Surrounded Regions
Problem: LeetCode 130
Difficulty: Medium
Pattern: Graph + DFS + Matrix + Boundary Traversal

Approach:
Use DFS starting from all boundary cells containing 'O'.

MAIN IDEA:

We need to capture all regions of 'O' that are completely
surrounded by 'X'.

An 'O' is surrounded if it cannot reach any boundary cell
by moving up, down, left, or right through other 'O' cells.

Instead of finding surrounded regions directly,
we find the regions that CANNOT be surrounded.

Why?

Any 'O' connected to the boundary is safe.
It must remain 'O'.

We temporarily mark these safe cells as 'S'.

After marking all safe cells:

1. Remaining 'O' -> 'X'
   These are surrounded regions.

2. 'S' -> 'O'
   These are safe regions that must be preserved.

STEP-BY-STEP LOGIC:

PART 1: DFS FUNCTION

1. Check whether the current row and column are valid.

   Invalid conditions:

   row < 0
   row >= board.length
   col < 0
   col >= board[0].length

   If invalid, return.

2. Check whether the current cell is 'O'.

   If it is not 'O', return.

   Why?

   We only want to explore connected 'O' cells.
   We must not cross 'X' or revisit already marked 'S'.

3. Mark the current cell as 'S'.

   board[row][col] = 'S';

   This means:
   This cell is connected to the boundary and is safe.

   Marking it immediately also prevents revisiting it.

4. Explore all four directions:

   Up    -> row - 1, col
   Down  -> row + 1, col
   Left  -> row, col - 1
   Right -> row, col + 1

   Call DFS for every direction.

PART 2: SOLVE FUNCTION

STEP 1: Traverse the entire board.

For every cell, check whether it belongs to the boundary.

A cell is on the boundary if:

   i == 0
   OR i == board.length - 1
   OR j == 0
   OR j == board[i].length - 1

STEP 2: If a boundary cell contains 'O':

   Call DFS(board, i, j).

   DFS will mark that boundary 'O' and every connected
   'O' as 'S'.

   These cells are safe and must not be captured.

STEP 3: After processing all boundary cells,
traverse the complete board again.

For every cell:

   If board[i][j] == 'O':
       Change it to 'X'.

   If board[i][j] == 'S':
       Change it back to 'O'.

WHY DOES THIS WORK?

There are only two possibilities for an 'O':

CASE 1: It is connected to the boundary.

   DFS marks it as 'S'.

   During the final traversal:
       'S' becomes 'O'.

   So it is preserved.

CASE 2: It is NOT connected to the boundary.

   DFS never reaches it.

   It remains 'O'.

   During the final traversal:
       'O' becomes 'X'.

   So it is captured.

KEY OBSERVATIONS:

1. Why do we start DFS from boundary cells?

   Because only boundary-connected 'O' cells are guaranteed
   to be safe.

2. Why do we use 'S'?

   We need a temporary marker to distinguish safe 'O' cells
   from surrounded 'O' cells.

3. Why mark a cell before exploring its neighbours?

   board[row][col] = 'S';

   This prevents the same cell from being visited repeatedly.

   Without marking it, DFS could move between neighbouring
   'O' cells indefinitely.

4. Why explore four directions?

   The problem allows connections only through:

   Up, Down, Left and Right.

   Diagonal connections do not count.

5. Why do we need two traversals?

   First traversal:
       Identify and protect safe regions.

   Second traversal:
       Capture surrounded regions and restore safe regions.

6. Why don't we need a separate visited[] array?

   Because we use the board itself.

   Changing 'O' to 'S' tells us that the cell is already visited.

WALKTHROUGH:

Consider this board:

    X X X X
    X O O X
    X X O X
    X O X X

Dimensions:

   Rows = 4
   Columns = 4

STEP 1: Check all boundary cells.

Boundary cells containing 'O':

   (3,1)

All other boundary cells contain 'X'.

STEP 2: Start DFS from (3,1).

Mark it as 'S'.

Board becomes:

    X X X X
    X O O X
    X X O X
    X S X X

DFS checks all four neighbours of (3,1).

They are either outside the board or contain 'X'.

So DFS finishes.

STEP 3: Perform the second traversal.

Check every cell.

The remaining 'O' cells are:

   (1,1)
   (1,2)
   (2,2)

None of them was reached from the boundary.

Therefore, convert them to 'X'.

The temporary 'S' at (3,1) becomes 'O'.

FINAL BOARD:

    X X X X
    X X X X
    X X X X
    X O X X

The surrounded region has been captured.
The boundary-connected region has been preserved.

COMPLEXITY ANALYSIS:

Let:
m = Number of rows
n = Number of columns

Time Complexity: O(m * n)

First traversal:
- We inspect all boundary cells.
- DFS visits each safe cell at most once.

Second traversal:
- We inspect every cell once.

Therefore, total time complexity is O(m * n).

Auxiliary Space Complexity: O(m * n) in the worst case.

- No separate visited array is used.
- The recursive DFS call stack can grow up to O(m * n)
  if a large connected region of 'O' cells exists.

The board itself is modified in place.

ORIGINAL IMPLEMENTATION:

The implementation below preserves the submitted code.
*/

class Solution {
    public void DFS(char[][] board, int row, int col){
        if(row<0 || row>=board.length || col<0 || col>=board[0].length)
            return;
        if(board[row][col] != 'O')
            return;
        board[row][col] = 'S';

        int [] x ={-1, 1, 0, 0};
        int [] y ={0, 0, -1, 1};

        for(int i =0; i < 4;i++){
            DFS(board,row+x[i],col+y[i]);
        }

    }
    public void solve(char[][] board) {

        for(int i =0; i <board.length;i++){
            for(int j =0;j<board[i].length;j++){
                if(i==0 || i==board.length-1 || j==0 || j==board[i].length-1){
                    if( board[i][j]=='O')
                        DFS(board,i,j);
                }
                else
                    continue;
            }
        }

        for(int i =0; i <board.length;i++){
            for(int j =0;j<board[i].length;j++){
                if(board[i][j] == 'O')
                    board[i][j] = 'X';
                if(board[i][j]  == 'S')
                    board[i][j] = 'O';
            }
        }



    }
}
