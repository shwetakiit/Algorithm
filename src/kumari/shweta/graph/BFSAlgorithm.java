/**
 * @author Shweta Kumari
 *2026-12-02
 */
package kumari.shweta.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * BFS Traversal --> 
 * 
 */
public class BFSAlgorithm {

	/**
	 * @param edges
	 * @param N
	 * @param E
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
		for (int i = 0; i < N; i++) {
			System.out.println(i + "-> " + graph[i]);
		}

		return graph;

	}

	/**
	 * TC -> O(N+E)  SC -> O(N)
	 * @param edges
	 * @param N
	 * @param E
	 */
	public static void BFSTraversal(int[][] edges, int N, int E) {
		List<Integer>[] graph = createDirectedGraph(edges, N, E);
		boolean[] visited = new boolean[N];

		for (int i = 0; i < N; i++) {
			if (!visited[i]) {
				bfs(graph, i, visited);
			}

		}

	}

	/**
	 * @param graph
	 * @param i
	 * @param visited
	 */
	private static void bfs(List<Integer>[] graph, int src, boolean[] visited) {
		Queue<Integer> queue = new ArrayDeque<>();
		queue.offer(src);
		System.out.println(src);
		visited[src] = true;
		while (!queue.isEmpty()) {
			int element = queue.poll();
			for (int nbr : graph[element]) {
				if (!visited[nbr]) {
					queue.offer(nbr);
					visited[nbr] = true;
					System.out.println(nbr);
				}
			}
		}

	}

	public static void main(String[] args) {
		int N = 4; // No of nodes 0,1,2,3,
		int E = 5; // E no of edges
		// Given edges
		int[][] edges = { { 0, 1 }, { 1, 2 }, { 1, 4 }, { 2, 3 }, { 3, 1 }, { 5, 6 }, { 6, 7 } };
		BFSTraversal(edges, 8, 7);
	}
}
