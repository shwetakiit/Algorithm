/**
 * @author Shweta Kumari
 *2026-12-09
 */
package kumari.shweta.graph;

import java.util.ArrayList;
import java.util.List;


/**
 * Find Cycle in graph.
 *
 */
public class FindCycleInGraph {

	/**
	 * @param edges
	 * @param n
	 * @param e
	 * 
	 *              TC --> O(N+E) SC --> O(N)
	 */
	private static boolean findCycle(int[][] edges, int N, int E) {
		ArrayList<Integer>[] graph = (ArrayList<Integer>[]) createDirectedGraph(edges, N, E);
		boolean visited[] = new boolean[N];
		boolean path[] = new boolean[N];

		for (int i = 0; i < N; i++) {
			if (!visited[i] && dfs(graph, i, visited, path)) {
				return true;

			}
		}
		return false;
	}

	/**
	 * @param graph
	 * @param i
	 * @param visited
	 * @return
	 */
	private static boolean dfs(ArrayList<Integer>[] graph, int src, boolean[] visited, boolean[] path) {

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
	 * @param edges
	 * @param n
	 * @param e
	 */
	private static List<Integer>[] createDirectedGraph(int[][] edges, int N, int E) {
		List<Integer>[] graph = new ArrayList[N];
		for (int i = 0; i < N; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < E; i++) {
			int n1 = edges[i][0];
			int n2 = edges[i][1];
			graph[n1].add(n2);
		}
		return graph;
	}

	public static void main(String[] args) {

		int N = 5;
		int E = 5;
		int[][] edges = { { 0, 1 }, { 1, 2 }, { 1, 4 }, { 2, 3 }, { 3, 1 } }; //Cycle
		int [][] edges1= {{0,1},{1,2},{1,3},{1,4},{2,3}}; //No cycle 

		System.out.print("Is cycle availabe  " + findCycle(edges1, N, E));

	}
}
