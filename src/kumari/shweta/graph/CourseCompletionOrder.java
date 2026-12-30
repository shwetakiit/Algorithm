/**
 * @author Shweta Kumari
 *2026-12-30
 */
package kumari.shweta.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
/*
/Course Schedule / Dependency Resolution

There are numCourses courses numbered from 0 to numCourses - 1.
You are given prerequisite relationships:
prerequisites[i] = [a, b]
which means course b must be completed before course a.
Return a valid order in which all courses can be completed. If it is impossible because of a circular dependency, return an empty array.
Example 1:
Input:
numCourses = 4
prerequisites = [[1,0],[2,0],[3,1],[3,2]]
Output:
[0,1,2,3]
Another valid output could be:
[0,2,1,3]
Example 2:
Input:
numCourses = 2
prerequisites = [[1,0],[0,1]]
Output:[]
Explanation:
Course 0 depends on 1, while 1 depends on 0, creating a cycle.
Constraints:
1 <= numCourses <= 10^5
0 <= prerequisites.length <= 2 * 10^5
Each prerequisite pair contains two different course numbers.
Follow-up: How would you modify the solution to identify and return the courses involved in a dependency cycle?
*/
public class CourseCompletionOrder {
	
	//TC -O(N+E) SC -> O(N)
	public static int[] findOrder(int numCourses, int[][] prerequisites) {
		ArrayList<Integer> result = new ArrayList<>();
		ArrayList<Integer>[] graph = createGraph(numCourses, prerequisites.length, prerequisites);
		int inDegree[] = new int[numCourses];

		for (int i = 0; i < numCourses; i++) {
			for (int nbr : graph[i]) {
				inDegree[nbr]++;
			}
		}

		/*
		 * for(int i=0;i<numCourses;i++) { System.out.print(inDegree[i]); }
		 */

		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < numCourses; i++) {

			if (inDegree[i] == 0) {
				queue.offer(i);
				result.add(i);
			}
		}

		while (queue.isEmpty() == false) {

			int x = queue.poll();
			for (int nbr : graph[x]) {
				inDegree[nbr]--;
				if (inDegree[nbr] == 0) {
					queue.offer(nbr);
					result.add(nbr);
				}
			}

		}
		// Note if Can't finish all courses then return empty array
		if (result.size() != numCourses) {
			result.clear();
			System.out.print(result);
			return new int[0];
		}

		int[] ar = new int[numCourses];
		for (int i = 0; i < numCourses; i++) {
			ar[i] = result.get(i);
		}

		System.out.print(result);

		return ar;

	}

	/**
	 * @param numCourses
	 * @param length
	 * @param prerequisites
	 */
	private static ArrayList<Integer>[] createGraph(int N, int E, int[][] prerequisites) {
		ArrayList<Integer>[] graph = new ArrayList[N];
		for (int i = 0; i < N; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < E; i++) {
			int course2 = prerequisites[i][0];
			int course1 = prerequisites[i][1];
			graph[course1].add(course2);

		}

		return graph;

	}

	public static void main(String[] args) {

		int numCourses = 4;
		int[][] prerequisites = { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } };

		// int numCourses = 2;
		// int[][] prerequisites = {{1,0},{0,1}};

		// int numCourses = 2;
		// int[][] prerequisites = {{1,0}};

		// int numCourses = 3;
		// int[][] prerequisites = {{1,0},{1,2},{0,1}};

		findOrder(numCourses, prerequisites);
	}
}
