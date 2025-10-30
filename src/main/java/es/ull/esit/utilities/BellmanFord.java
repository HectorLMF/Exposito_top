package es.ull.esit.utilities;

import java.util.ArrayList;

/**
 * BellmanFord shortest-path helper used by the project.
 *
 * This class computes shortest paths on a weight matrix using the Bellman-Ford
 * relaxation algorithm and builds a path from source (0) to destination (nodes-1).
 *
 * It is instrumented with basic Doxygen/Javadoc comments so documentation tools
 * can extract API information.
 */
public class BellmanFord {

    /**
     *
     */
    private static final int INFINITY = 999999;
    /**
     *
     */
    private final int[][] distanceMatrix;
    /**
     *
     */
    private ArrayList<Integer> edges1 = null;
    /**
     *
     */
    private ArrayList<Integer> edges2 = null;
    /**
     *
     */
    private final int nodes;
    /**
     *
     */
    private final ArrayList<Integer> path;
    /**
     *
     */
    private int[] distances = null;
    /**
     *
     */
    private int value;

    /**
     *
     * @param distanceMatrix
     * @param nodes
     * @param path
     */
    public BellmanFord(int[][] distanceMatrix, int nodes, ArrayList<Integer> path) {
        this.distanceMatrix = distanceMatrix;
        this.nodes = nodes;
        this.path = path;
        this.calculateEdges();
        this.value = BellmanFord.INFINITY;
    }

    /**
     *
     */
    private void calculateEdges() {
        this.edges1 = new ArrayList<>();
        this.edges2 = new ArrayList<>();
        for (int i = 0; i < this.nodes; i++) {
            for (int j = 0; j < this.nodes; j++) {
                if (this.distanceMatrix[i][j] != Integer.MAX_VALUE) {
                    this.edges1.add(i);
                    this.edges2.add(j);
                }
            }
        }
    }

    /**
     *
     * @return
     */
    /**
     * Returns the distance array computed after {@link #solve()} is run.
     *
     * @return distances from source to each node (INFINITY if not reachable)
     */
    public int[] getDistances() {
        return this.distances;
    }

    /**
     *
     * @return
     */
    /**
     * Returns the value associated with the computed path (negative of the
     * distance to the last node in this implementation).
     *
     * @return path value (implementation-specific)
     */
    public int getValue() {
        return this.value;
    }

    /**
     *
     */
    /**
     * Runs the Bellman-Ford relaxation algorithm to compute shortest paths from
     * node 0 to all nodes. After calling this method, {@link #getDistances()} and
     * {@link #getValue()} will return computed results and the {@code path}
     * field will contain the reconstructed path from destination back to source.
     */
    public void solve() {
        int numEdges = this.edges1.size();
        int[] predecessor = new int[this.nodes];
        this.distances = new int[this.nodes];
        for (int i = 0; i < this.nodes; i++) {
            this.distances[i] = BellmanFord.INFINITY;
            predecessor[i] = -1;
        }
        this.distances[0] = 0;
        for (int i = 0; i < (this.nodes - 1); i++) {
            for (int j = 0; j < numEdges; j++) {
                int u = this.edges1.get(j);
                int v = this.edges2.get(j);
                if (this.distances[v] > this.distances[u] + this.distanceMatrix[u][v]) {
                    this.distances[v] = this.distances[u] + this.distanceMatrix[u][v];
                    predecessor[v] = u;
                }
            }
        }
        this.path.add(this.nodes - 1);
        int pred = predecessor[this.nodes - 1];
        while (pred != -1) {
            this.path.add(pred);
            pred = predecessor[pred];
        }
        this.value = -this.distances[this.nodes - 1];
    }
}
