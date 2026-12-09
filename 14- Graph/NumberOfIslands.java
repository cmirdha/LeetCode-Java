
/*
Problem Name: Number of Islands
LeetCode Number: 200
Difficulty: Medium
Pattern: Graph / DFS / Connected Components

Approach:
1. Get the number of rows (m) and columns (n) in the grid.
2. Traverse every cell using nested for loops.
3. If the current cell contains '0', skip it because it is water.
4. If the current cell contains '1':
   - Increment the island count.
   - Start DFS from that cell.
5. In DFS:
   - Check whether the current position is outside the grid.
   - If it is outside, return.
   - If the current cell is '0', return.
   - Otherwise, mark the current cell as '0'.
6. Explore all four neighbouring directions:
   - Up
   - Down
   - Left
   - Right
7. Continue DFS until all connected land cells are visited.
8. Return the total island count.

Step-by-Step Logic:
- Start scanning the grid from the top-left cell.
- Whenever an unvisited land cell ('1') is found, a new island is discovered.
- Increment the island count.
- Call DFS to explore the entire connected island.
- Mark every visited land cell as '0' to prevent revisiting it.
- DFS explores all four directions recursively.
- Once DFS finishes, the entire island has been visited.
- Continue scanning the remaining cells.
- Every remaining unvisited land cell represents a new island.
- Return the final island count.

Key Observations:
- DFS stands for Depth First Search.
- An island is a connected group of land cells ('1').
- Only horizontal and vertical connections are considered.
- Diagonal connections do not form an island.
- One DFS call explores one complete connected component.
- Marking visited land as '0' prevents infinite recursion.
- The original grid is modified during traversal.
- No separate visited array is required.
- Every island is counted exactly once.
- Recursive DFS can cause StackOverflowError for very large grids.

Walkthrough:
Input Grid:
[
  ['1', '1', '0'],
  ['1', '0', '0'],
  ['0', '0', '1']
]

Initial Island Count:
0

Step 1:
- Visit cell (0,0).
- It contains '1'.
- Increment Island count to 1.
- Start DFS from (0,0).

Step 2:
- DFS visits (0,0), (0,1), and (1,0).
- Each visited land cell is changed to '0'.
- The entire first island is now visited.

Grid after first DFS:
[
  ['0', '0', '0'],
  ['0', '0', '0'],
  ['0', '0', '1']
]

Step 3:
- Continue scanning the grid.
- Reach cell (2,2).
- It contains '1'.
- Increment Island count to 2.
- Start DFS from (2,2).
- DFS marks this cell as '0'.

Final Grid:
[
  ['0', '0', '0'],
  ['0', '0', '0'],
  ['0', '0', '0']
]

Final Island Count:
2

Complexity Analysis:
Time Complexity: O(m * n)
- Every cell is visited at most once as land.
- Each DFS call checks at most four neighbours.
- m represents the number of rows.
- n represents the number of columns.

Auxiliary Space: O(m * n)
- Recursive DFS can reach a maximum depth of O(m * n) in the worst case.
- No separate visited array is used.
- The modified input grid is not counted as auxiliary space.
*/

// Original Implementation
class Solution {
    int Island=0;

    public void DFS(char[][] grid,int i, int j , int m, int n){
        if(i < 0 || i >=m || j<0 || j>=n)
            return;
        if(grid[i][j] == '0')
            return;

        grid[i][j] ='0';

        int [] x = {-1,1,0,0};
        int [] y = {0,0,-1,1};

        for(int a =0;a<4;a++){
            DFS(grid, i+x[a], j+y[a], m, n) ;
        }
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;


        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(grid[i][j] == '1'){
                    Island++;
                    DFS(grid, i, j,m ,n);
                }
            }
        }
        return Island;
    }
}
