
/*
Problem Name: Number of Provinces
LeetCode Number: 547
Difficulty: Medium
Pattern: Graph / DFS / Connected Components

Approach:
1. Create a boolean visited array to track visited cities.
2. Initialize a province counter to 0.
3. Traverse all cities using a for loop.
4. If the current city is already visited, skip it.
5. If the current city is unvisited:
   - Increment the province count.
   - Start DFS from that city.
6. In DFS:
   - Check whether the current city is already visited.
   - If visited, return.
   - Otherwise, mark the current city as visited.
7. Iterate through all cities using another for loop.
8. Check whether the current city is directly connected to another city.
9. If a connected city is unvisited:
   - Recursively call DFS for that city.
10. Continue until all connected cities are visited.
11. Return the total province count.

Step-by-Step Logic:
- Start traversing from city 0.
- If the city is unvisited, it represents a new province.
- Increment the province count.
- Start DFS to explore all cities connected directly or indirectly.
- Mark every visited city as true.
- Check the adjacency matrix to find connected cities.
- Recursively visit every connected and unvisited city.
- Once DFS finishes, the entire province has been explored.
- Continue checking the remaining cities.
- If another unvisited city is found, it belongs to a new province.
- Start another DFS and increment the province count.
- Stop when all cities have been visited.
- Return the final province count.

Key Observations:
- A province is a group of cities connected directly or indirectly.
- The adjacency matrix represents connections between cities.
- isConnected[i][j] == 1 means city i is directly connected to city j.
- DFS explores all cities belonging to the same province.
- The visited array prevents revisiting cities.
- One DFS call explores one complete connected component.
- The outer loop starts a new DFS only for an unvisited city.
- The number of DFS starting points equals the number of provinces.
- The graph is undirected, so the adjacency matrix is symmetric.
- This implementation uses an adjacency matrix instead of an adjacency list.

Walkthrough:
Input:
isConnected = [
  [1, 1, 0, 0],
  [1, 1, 0, 0],
  [0, 0, 1, 1],
  [0, 0, 1, 1]
]

Initial State:
city = [false, false, false, false]
province = 0

Step 1: i = 0
- City 0 is unvisited.
- Increment province to 1.
- Start DFS from city 0.
- Mark city 0 as visited.
- City 0 is connected to city 1.
- Start DFS from city 1.
- Mark city 1 as visited.
- No other unvisited connected cities exist.
- DFS finishes.

Visited Array:
[true, true, false, false]

Step 2: i = 1
- City 1 is already visited.
- Skip it.

Step 3: i = 2
- City 2 is unvisited.
- Increment province to 2.
- Start DFS from city 2.
- Mark city 2 as visited.
- City 2 is connected to city 3.
- Start DFS from city 3.
- Mark city 3 as visited.
- No other unvisited connected cities exist.
- DFS finishes.

Visited Array:
[true, true, true, true]

Step 4: i = 3
- City 3 is already visited.
- Skip it.

Final Province Count:
2

Complexity Analysis:
Time Complexity: O(n * n)
- The outer loop checks all n cities.
- DFS scans all n columns of the adjacency matrix for each visited city.
- Each city is visited only once.
- Therefore, the total time complexity is O(n²).

Auxiliary Space: O(n)
- Visited array requires O(n).
- Recursive DFS stack requires O(n) in the worst case.
- No additional adjacency list is created because the matrix is already provided.
*/

// Original Implementation
class Solution {

    boolean [] city;

    public void DFS(int[][] isConnected, int i) {
        if(city[i])
            return;
        city[i] = true;

        for(int j =0;j<isConnected.length;j++){
            if(isConnected[i][j] ==1 && !city[j])
                DFS(isConnected, j);

        }

    }

    public int findCircleNum(int[][] isConnected) {
        int province =0;
        int n = isConnected.length;
        city = new boolean [n];

        for (int i = 0; i < n; i++) {
            if (!city[i]) {
                province++;
                DFS(isConnected, i) ;
            }

        }


        return province;

    }
}
