import java.util.*;

// Edge Class
class Edge {

    int to;
    int weight;

    Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}

public class PuneMumbaiDijkstra {

    // Vertex Names
    static String[] names = {
        "KIR", "URS", "KHA",
        "TLG", "KRD", "DEH",
        "PUN"
    };

    // -------------------------------
    // Dijkstra with Path Tracking
    // -------------------------------
    static int[][] dijkstraWithPath(
            int n,
            List<List<Edge>> adj,
            int source) {

        int[] dist = new int[n];
        int[] parent = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[source] = 0;

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) ->
                    Integer.compare(a[0], b[0])
            );

        pq.offer(new int[]{0, source});

        System.out.println(
            "\n===== DIJKSTRA EXECUTION =====\n"
        );

        while (!pq.isEmpty()) {

            int[] top = pq.poll();

            int d = top[0];
            int u = top[1];

            // TODO 1: Stale Skip
            if (d > dist[u])
                continue;

            System.out.println(
                "Extracted from PQ: "
                + names[u]
                + " with distance "
                + d
            );

            // TODO 2: Relaxation
            for (Edge e : adj.get(u)) {

                int newDist =
                    dist[u] + e.weight;

                System.out.println(
                    "Checking Edge: "
                    + names[u]
                    + " -> "
                    + names[e.to]
                    + " ("
                    + e.weight + ")"
                );

                if (newDist < dist[e.to]) {

                    dist[e.to] = newDist;

                    parent[e.to] = u;

                    pq.offer(
                        new int[]{
                            newDist,
                            e.to
                        }
                    );

                    System.out.println(
                        "Updated Distance of "
                        + names[e.to]
                        + " = "
                        + newDist
                    );
                }
                else {

                    System.out.println(
                        "No Update Required"
                    );
                }
            }

            System.out.println();
        }

        return new int[][]{
            dist,
            parent
        };
    }

    // -------------------------------
    // Reconstruct Path
    // -------------------------------
    static List<Integer> reconstructPath(
            int[] parent,
            int target) {

        LinkedList<Integer> path =
            new LinkedList<>();

        // TODO 3
        while (target != -1) {

            path.addFirst(target);

            target = parent[target];
        }

        return path;
    }

    // -------------------------------
    // Main Function
    // -------------------------------
    public static void main(String[] args) {

        int n = 7;

        List<List<Edge>> adj =
            new ArrayList<>();

        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        // ---------------------------------
        // ORIGINAL GRAPH
        // ---------------------------------

        adj.get(0).add(new Edge(1, 12)); // KIR->URS
        adj.get(0).add(new Edge(2, 15)); // KIR->KHA

        adj.get(1).add(new Edge(3, 18)); // URS->TLG
        adj.get(1).add(new Edge(2, 8));  // URS->KHA

        adj.get(2).add(new Edge(4, 14)); // KHA->KRD

        adj.get(3).add(new Edge(5, 20)); // TLG->DEH

        adj.get(4).add(new Edge(5, 16)); // KRD->DEH

        adj.get(5).add(new Edge(6, 10)); // DEH->PUN

        // ==========================================
        // (a) ORIGINAL DIJKSTRA
        // ==========================================

        System.out.println(
            "===================================="
        );

        System.out.println(
            "(a) ORIGINAL SHORTEST PATH"
        );

        System.out.println(
            "===================================="
        );

        int[][] result =
            dijkstraWithPath(
                n,
                adj,
                0
            );

        int[] dist = result[0];
        int[] parent = result[1];

        List<Integer> path =
            reconstructPath(parent, 6);

        System.out.println(
            "\n===== FINAL SHORTEST PATH ====="
        );

        for (int i = 0; i < path.size(); i++) {

            System.out.print(
                names[path.get(i)]
            );

            if (i != path.size() - 1)
                System.out.print(" -> ");
        }

        System.out.println(
            "\nTotal Toll Cost = ₹"
            + dist[6]
        );

        // ==========================================
        // (b) DYNAMIC UPDATE
        // ==========================================

        System.out.println(
            "\n===================================="
        );

        System.out.println(
            "(b) DYNAMIC EDGE UPDATE"
        );

        System.out.println(
            "===================================="
        );

        System.out.println(
            "\nUpdating URS -> TLG from ₹18 to ₹40"
        );

        // Update edge weight
        for (Edge e : adj.get(1)) {

            if (e.to == 3) {

                e.weight = 40;
            }
        }

        // Recompute Dijkstra
        int[][] updatedResult =
            dijkstraWithPath(
                n,
                adj,
                0
            );

        int[] updatedDist =
            updatedResult[0];

        int[] updatedParent =
            updatedResult[1];

        List<Integer> updatedPath =
            reconstructPath(
                updatedParent,
                6
            );

        System.out.println(
            "\n===== NEW SHORTEST PATH ====="
        );

        for (int i = 0; i < updatedPath.size(); i++) {

            System.out.print(
                names[updatedPath.get(i)]
            );

            if (i != updatedPath.size() - 1)
                System.out.print(" -> ");
        }

        System.out.println(
            "\nNew Total Toll Cost = ₹"
            + updatedDist[6]
        );

        System.out.println(
            "\nDid optimal path change?"
        );

        System.out.println(
            "NO. Original shortest path remains optimal."
        );

        // ==========================================
        // (c) COMPLEXITY ANALYSIS
        // ==========================================

        System.out.println(
            "\n===================================="
        );

        System.out.println(
            "(c) COMPLEXITY ANALYSIS"
        );

        System.out.println(
            "===================================="
        );

        System.out.println(
            "\nTime Complexity:"
        );

        System.out.println(
            "O((V + E) log V)"
        );

        System.out.println(
            "\nWhy Binary Heap?"
        );

        System.out.println(
            "- Easier implementation"
        );

        System.out.println(
            "- Faster in practice"
        );

        System.out.println(
            "- Lower memory overhead"
        );

        System.out.println(
            "- Better cache locality"
        );

        System.out.println(
            "\nOperation Count:"
        );

        System.out.println(
            "Vertices (V) = 7"
        );

        System.out.println(
            "Edges (E) = 8"
        );

        System.out.println(
            "Approx Operations = V + E = 15"
        );

        // ==========================================
        // (d) DYNAMIC GRAPH STRATEGIES
        // ==========================================

        System.out.println(
            "\n===================================="
        );

        System.out.println(
            "(d) DYNAMIC RE-ROUTING STRATEGIES"
        );

        System.out.println(
            "===================================="
        );

        System.out.println(
            "\n1. Full Recompute:"
        );

        System.out.println(
            "Runs Dijkstra again after every toll update."
        );

        System.out.println(
            "Simple but computationally expensive."
        );

        System.out.println(
            "\n2. Incremental Update:"
        );

        System.out.println(
            "Updates only affected vertices."
        );

        System.out.println(
            "Efficient for frequent small changes."
        );

        System.out.println(
            "\n3. Batch Recompute:"
        );

        System.out.println(
            "Waits for multiple updates before recomputation."
        );

        System.out.println(
            "Reduces CPU usage but paths may become outdated."
        );

        System.out.println(
            "\nBest Strategy for Dispatcher:"
        );

        System.out.println(
            "Incremental Update"
        );

        System.out.println(
            "because tolls update every 5 minutes and"
        );

        System.out.println(
            "approximately 10 trucks arrive per minute."
        );
    }
}