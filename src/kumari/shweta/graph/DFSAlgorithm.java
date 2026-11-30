/**
 * @author Shweta Kumari
 *2026-11-30
 */
package kumari.shweta.graph;

import java.util.ArrayList;
import java.util.List;


public class DFSAlgorithm {
	
	/**
	 * 
	 * TC --O(N+E) SC -->O(N)
	 * @param edges
	 * @param n
	 * @param e
	 */
	private static void DFSTraversal(int[][] edges, int N, int E) {
     
		ArrayList<Integer>[] graph= (ArrayList<Integer>[]) createDirectedGraph(edges, N, E);
		
	       boolean visited[]=new boolean[N];
	       
	       for(int i =0;i<N;i++) {
	    	   if(!visited[i]) {
	    		dfs(graph,i,visited);
	    	   }
	    	   
	       }
		
		
	}

	
	/**
	 * @param graph
	 * @param i
	 * @param visited
	 */
	private static void dfs(ArrayList<Integer>[] graph, int src, boolean[] visited) {
		
		System.out.print(src+" ");
		visited[src]=true;
		for(int nbr : graph[src]) {
			if(!visited[nbr]) {
				dfs(graph,nbr, visited);
			}
		}
	}


	/**
	 * @param edges
	 * @param n
	 * @param e
	 */
	private static List<Integer>[] createDirectedGraph(int[][] edges, int N, int E) {
		List<Integer>[] graph=new ArrayList[N]; //Array which contains list 
		
		for(int i=0;i<N;i++) {
			graph[i]=new ArrayList<Integer>(); //By default array contains null here so assign arraylist at each index of graph array
		}
		for(int i =0;i<E;i++) {
			int n1=edges[i][0];
			int n2=edges[i][1];
			graph[n1].add(n2);
		
		}
		
		return graph;
		
		
	}
	public static void main(String[] args) {
		
		// Number of nodes and edges
				int N = 4; //No of nodes   0,1,2,3,
				int E = 5; //E no of edges  

				// Given edges
				int[][] edges = { { 0, 1 }, { 0, 2 }, { 1, 2 }, { 2, 3 }, { 3, 1 } };
		        createDirectedGraph(edges, N, E);
		        DFSTraversal(edges,N,E);
		
	}

	
	

}
