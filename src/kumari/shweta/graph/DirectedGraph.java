/**
 * @author Shweta Kumari
 *2026-11-28
 */
package kumari.shweta.graph;

import java.util.ArrayList;
import java.util.List;

public class DirectedGraph {

	public static void createDirectedGraph(int edges[][], int N, int E) {

		List<Integer>[] graph = new ArrayList[N]; // Array contains list of node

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
	}

	public static void main(String[] args) {
		// Number of nodes and edges
		int N = 4;
		int E = 5;

		// Given edges
		int[][] edges = { { 0, 1 }, { 0, 2 }, { 1, 2 }, { 2, 3 }, { 3, 1 } };
        createDirectedGraph(edges, N, E);
	}
}
