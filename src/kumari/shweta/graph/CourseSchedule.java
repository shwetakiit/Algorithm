/**
 * @author Shweta Kumari
 *2026-12-31
 */
package kumari.shweta.graph;

import java.util.ArrayList;

/*There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai.
For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.
Return true if you can finish all courses. Otherwise, return false.
Example 1:
Input: numCourses = 2, prerequisites = [[1,0]]
Output: true
Explanation: There are a total of 2 courses to take. 
To take course 1 you should have finished course 0. So it is possible.
Example 2:
Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
Output: false
Explanation: There are a total of 2 courses to take. 
To take course 1 you should have finished course 0, and to take course 0 you should also have finished course 1. So it is impossible.
 Constraints:

1 <= numCourses <= 2000
0 <= prerequisites.length <= 5000
prerequisites[i].length == 2
0 <= ai, bi < numCourses
All the pairs prerequisites[i] are unique.
*/
public class CourseSchedule {

	/**
	 * If a graph contains a cycle, completing all the courses is impossible because
	 * each course depends on the other as a prerequisite, creating a circular
	 * dependency.
	 * 
	 * @param numCourses
	 * @param prerequisites
	 * @return
	 */
	public static boolean canFinish(int numCourses, int[][] prerequisites) {

		ArrayList<Integer>[] graph = createGraph(numCourses, prerequisites.length, prerequisites);

		boolean isCyclicGraph = isCyclicGraph(graph, numCourses);
		if (isCyclicGraph) {
			return false;
		}
		return true;

	}

	/**
	 * @param graph
	 * @param numCourses
	 */
	private static boolean isCyclicGraph(ArrayList<Integer>[] graph, int numCourses) {
		boolean visited[] = new boolean[numCourses];
		boolean path[] = new boolean[numCourses];

		for (int i = 0; i < numCourses; i++) {

			if (!visited[i] && dfs(graph, i, visited, path)) {
				return true;
			}

		}

		return false;

	}

	public static boolean dfs(ArrayList<Integer>[] graph, int src, boolean[] visited, boolean[] path) {

		visited[src] = true;
		path[src] = true;

		for (int nbr : graph[src]) {

			if (path[nbr] == true) {
				return true;
			}
			if (!visited[nbr] && dfs(graph, nbr, visited, path)) {
				return true;
			}
		}

		path[src] = false;

		return false;

	}

	/**
	 * @param numCourses
	 * @param prerequisites
	 * @param length
	 * @return
	 */
	private static ArrayList<Integer>[] createGraph(int N, int E, int[][] prerequisites) {

		// Create AdjacencyList
		ArrayList<Integer>[] graph = new ArrayList[N];

		for (int i = 0; i < N; i++) {
			graph[i] = new ArrayList<>();
		}
		for (int i = 0; i < E; i++) {
			int course = prerequisites[i][0];
			int preReqCourse = prerequisites[i][1];
			graph[preReqCourse].add(course);
		}

		return graph;

	}

	public static void main(String[] args) {
		int nofCourse = 2;
		int[][] prerequisite = { { 1, 0 }, { 0, 1 } };
		System.out.print(canFinish(nofCourse, prerequisite));
	}
}
