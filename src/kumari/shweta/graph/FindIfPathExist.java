/**
 * @author Shweta Kumari
 *2026-12-25
 */
package kumari.shweta.graph;

import java.util.ArrayList;
import java.util.List;
/*
 * here is a bi-directional graph with n vertices, where each vertex is labeled
 * from 0 to n - 1 (inclusive). The edges in the graph are represented as a 2D
 * integer array edges, where each edges[i] = [ui, vi] denotes a bi-directional
 * edge between vertex ui and vertex vi. Every vertex pair is connected by at
 * most one edge, and no vertex has an edge to itself.
 * 
 * You want to determine if there is a valid path that exists from vertex source
 * to vertex destination.
 * 
 * Given edges and the integers n, source, and destination, return true if there
 * is a valid path from source to destination, or false otherwise.
 * 
 * Example 1:
 * Input: n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
 * Output: true Explanation: There are two paths from vertex 0 to vertex 2: - 0
 * → 1 → 2 - 0 → 2 Example 2:
 * 
 * 
 * Input: n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0,
 * destination = 5 Output: false Explanation: There is no path from vertex 0 to
 * vertex 5.
 * 
 * 
 * Constraints:
 * 
 * 1 <= n <= 2 * 105 0 <= edges.length <= 2 * 105 edges[i].length == 2 0 <= ui,
 * vi <= n - 1 ui != vi 0 <= source, destination <= n - 1 There are no duplicate
 * edges. There are no self edges.
 */
public class FindIfPathExist {

	/**
	 * @param edges
	 * @param n
	 * @param e
	 * @param source
	 * @param destination
	 * TC -> O(N+E) SC -> 
	 */
	private static boolean isPathExist(int[][] edges, int N, int E, int source, int destination) {

		if (source == destination) {
			return true;
		}

		List<Integer>[] graph = createGraph(edges, N, E);
		boolean visited[] = new boolean[N];

		return dfs(source, destination, graph, visited);
	}

	/**
	 * @param source
	 * @param destination
	 * @param graph
	 * @param visited
	 * @return
	 */
	private static boolean dfs(int source, int destination, List<Integer>[] graph, boolean[] visited) {
	
		//Destination found
		if (source == destination) {
			return true;
		}
		// Mark current node visited
		visited[source] = true;

		// Visit all neighbors
		for (int nbr : graph[source]) {
			if (!visited[nbr]) {
			  if(dfs(nbr, destination, graph, visited)) {
				  return true;
			  }
			}
		}

		return false;

	}

	/**
	 * @param graph
	 * @param n
	 * @param e
	 * @return
	 */
	private static List<Integer>[] createGraph(int[][] edges, int N, int E) {
		List<Integer>[] graph = new ArrayList[N];
		for (int i = 0; i < N; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < E; i++) {

			int n1 = edges[i][0];
			int n2 = edges[i][1];
			graph[n1].add(n2);
			graph[n2].add(n1);  //Graph is bidirection so we need to add n1 in n2 and n2 in n1

		}

		for (int i = 0; i < E; i++) {
			System.out.println(graph[i]);
		}
		return graph;

	}

	public static void main(String[] args) {

		int N = 3; // No of Node

		int[][] edges = { { 0, 1 }, { 1, 2 }, { 2, 0 } };
		int E = edges.length; // No of Edges
		int source = 0, destination = 2;
		System.out.println(
				"Is path exist between source and destination    " + isPathExist(edges, N, E, source, destination));

	}

}
