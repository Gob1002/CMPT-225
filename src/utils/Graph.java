package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Graph {

    /**
     * creates an empty graph on n nodes
     * the "names" of the vertices are 0,1,..,n-1
     * @param n - number of vertices in the graph
     */
		Map<Integer, ArrayList<Integer>> adjMap;
    private final int n;

    public Graph(int n) {
        this.n = n;
				this.adjMap = new HashMap<Integer, ArrayList<Integer>>();
        for (int v = 0; v < n; v++) {
            this.adjMap.put(v, new ArrayList<Integer>());
        }
    }

    /**
     * adds the edge (i,j) to the graph
     * no effect if i and j were already adjacent
     *
     * @param i, j - vertices in the graph
     */
    public void addEdge(int i, int j) {
				adjMap.get(i).add(j);
				adjMap.get(j).add(i);
    }

    /**
     * removes the edge (i,j) from the graph
     * no effect if i and j were not adjacent
     *
     * @param i, j - vertices in the graph
     */
		 public void removeEdge(int i, int j) {
				if (i < 0 || i >= n || j < 0 || j >= n) {
						return;
				}
				ArrayList<Integer> adjI = adjMap.get(i);
				ArrayList<Integer> adjJ = adjMap.get(j);
				if (adjI != null) {
						adjI.remove(Integer.valueOf(j));
				}
				if (adjJ != null && i != j) {
						adjJ.remove(Integer.valueOf(i));
				}
		}

    /**
     * @param i, j - vertices in the graph
     * @return true if (i,j) is an edge in the graph, and false otherwise
     */
    public boolean areAdjacent(int i, int j) {
				ArrayList<Integer> verticies = adjMap.get(i);
				if(verticies == null) return false;
				if(verticies.contains(j)) return true;
        return false;
    }

    /**
     * @param i - a vertex in the graph
     * @return the degree of i
     */
    public int degree(int i) {
				ArrayList<Integer> verticies = adjMap.get(i);
				if(verticies == null) return 0;
				return verticies.size();
    }

    /**
     * The iterator must output the neighbors of i in the increasing order
     * Assumption: the graph is not modified during the use of the iterator
     *
     * @param i - a vertex in the graph
     * @return an iterator that returns the neighbors of i
     */
    public Iterator<Integer> neighboursIterator(int i) {
				ArrayList<Integer> neighbors = adjMap.get(i);
				if (neighbors == null) {
						return new ArrayList<Integer>().iterator();
				}
				neighbors.sort(Comparator.naturalOrder());
				return neighbors.iterator();
		}

    /**
     * @return number of vertices in the graph
     */
    public int numberOfVertices() {
			return adjMap.keySet().size();
    }

    /**
     * @return number of edges in the graph
     */
    public int numberOfEdges() {
				int count = 0;
				for (ArrayList<Integer> neighbors : adjMap.values()) {
						count += neighbors.size();
				}
				// double counts edges
				return count / 2;
		}

		/**
     * @param i, j - vertices in the graph
     * @return distance between the vertices, or -1 if unreachable / out of bounds
     */
    public int distance(int i, int j) {
				if (i < 0 || i >= n || j < 0 || j >= n) {
						return -1;
				}
				if (i == j) {
						return 0;
				}

				Map<Integer, Integer> dist = new HashMap<Integer, Integer>();
				ArrayDeque<Integer> queue = new ArrayDeque<Integer>();

				dist.put(i, 0);
				queue.add(i);

				while (!queue.isEmpty()) {
						int current = queue.remove();
						int currentDist = dist.get(current);

						for (int neighbor : adjMap.getOrDefault(current, new ArrayList<Integer>())) {
								if (!dist.containsKey(neighbor)) {
										int nextDist = currentDist + 1;
										if (neighbor == j) {
												return nextDist;
										}
										dist.put(neighbor, nextDist);
										queue.add(neighbor);
								}
						}
				}

				return -1;
		}
}
