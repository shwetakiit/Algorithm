/**
 * @author Shweta Kumari
 *2027-01-01
 */
package kumari.shweta.graph;

import java.util.Arrays;

/*
You are given an m x n binary matrix grid. An island is a group of 1's (representing land) connected 4-directionally (horizontal or vertical.) You may assume all four edges of the grid are surrounded by water.
The area of an island is the number of cells with a value 1 in the island.
Return the maximum area of an island in grid. If there is no island, return 0.

Example 1:
Input: grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],
               [0,0,0,0,0,0,0,1,1,1,0,0,0],
               [0,1,1,0,1,0,0,0,0,0,0,0,0],
               [0,1,0,0,1,1,0,0,1,0,1,0,0],
               [0,1,0,0,1,1,0,0,1,1,1,0,0],
               [0,0,0,0,0,0,0,0,0,0,1,0,0],
               [0,0,0,0,0,0,0,1,1,1,0,0,0],
               [0,0,0,0,0,0,0,1,1,0,0,0,0]]
Output: 6
Explanation: The answer is not 11, because the island must be connected 4-directionally.

Example 2:
Input: grid = [[0,0,0,0,0,0,0,0]]
Output: 0
*/

public class MaxAreaOfIsland {

	public static int findMaxAreaOfIsland(int[][] grid) {

		int[] dx = { 1, 0, -1, 0 };
		int[] dy = { 0, -1, 0, 1 };

		int col = grid[0].length;
		int row = grid.length;
		int[][] visited = new int[row][col];
		int maxArea = 0;

		for (int node[] : visited) {
			Arrays.fill(node, 0); // Initialized visited as 0
		}

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				if (grid[i][j] == 1 && visited[i][j] == 0) {
					int area = dfs(grid, i, j, visited, dx, dy, row, col);
					maxArea = Math.max(maxArea, area);
				}
			}
		}

		return maxArea;

	}

	/**
	 * @param grid
	 * @param i
	 * @param j
	 * @param visited
	 * @param dx
	 * @param dy
	 * @param row
	 * @param col
	 */
	private static int dfs(int[][] grid, int i, int j, int[][] visited, int[] dx, int[] dy, int row, int col) {

		visited[i][j] = 1;
		int area = 1;
		for (int k = 0; k < dx.length; k++) {
			int ni = i + dx[k];
			int nj = j + dy[k];

			if (ni >= 0 && ni < row && nj >= 0 && nj < col && grid[ni][nj] == 1 && visited[ni][nj] == 0) {
				area += dfs(grid, ni, nj, visited, dx, dy, row, col);
			}
		}

		return area;
	}

	public static void main(String[] args) {

		int[][] grid = { { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0 },
				         { 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 },
				         { 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0 }, 
				         { 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0 },
				         { 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0 }, 
				         { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0 },
				         { 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 }, 
				         { 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0 } 
				       };

		System.out.print("Max area of island is " + findMaxAreaOfIsland(grid));

	}

}
