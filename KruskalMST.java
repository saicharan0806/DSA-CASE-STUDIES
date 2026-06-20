import java.util.*;

// Edge Class
class Edge implements Comparable<Edge> {

    String src, dest;
    int weight;

    Edge(String s, String d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    // Sort edges by weight
    public int compareTo(Edge e) {
        return this.weight - e.weight;
    }
}

// Kruskal MST Class
class KruskalMST {

    // Parent array for Union-Find
    static Map<String, String> parent = new HashMap<>();

    // Find operation
    static String find(String node) {

        if (parent.get(node).equals(node))
            return node;

        return find(parent.get(node));
    }

    // Union operation
    static void union(String a, String b) {

        String parentA = find(a);
        String parentB = find(b);

        parent.put(parentA, parentB);
    }

    public static void main(String[] args) {

        // List of stations
        String stations[] = {
            "DEL", "BPL", "MUM",
            "NGP", "HYD", "CHN"
        };

        // Initialize parent
        for (String s : stations)
            parent.put(s, s);

        // Create graph edges
        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge("DEL", "BPL", 700));
        edges.add(new Edge("DEL", "MUM", 1400));
        edges.add(new Edge("BPL", "MUM", 800));
        edges.add(new Edge("BPL", "NGP", 350));
        edges.add(new Edge("MUM", "NGP", 850));
        edges.add(new Edge("NGP", "HYD", 500));
        edges.add(new Edge("NGP", "CHN", 1100));
        edges.add(new Edge("HYD", "CHN", 600));

        // Sort edges
        Collections.sort(edges);

        System.out.println("===== SORTED EDGE LIST =====\n");

        for (Edge e : edges) {
            System.out.println(
                e.src + " - " + e.dest +
                " : " + e.weight
            );
        }

        System.out.println(
            "\n===== KRUSKAL MST PROCESS =====\n"
        );

        int totalCost = 0;

        ArrayList<Edge> mst = new ArrayList<>();

        // Process edges
        for (Edge e : edges) {

            System.out.println(
                "Checking Edge: "
                + e.src + " - " + e.dest +
                " (" + e.weight + ")"
            );

            String parent1 = find(e.src);
            String parent2 = find(e.dest);

            // No cycle
            if (!parent1.equals(parent2)) {

                System.out.println(
                    "Result: ACCEPTED"
                );

                union(e.src, e.dest);

                mst.add(e);

                totalCost += e.weight;

                System.out.println(
                    "Current Total Cost = "
                    + totalCost
                );
            }

            // Cycle formed
            else {

                System.out.println(
                    "Result: REJECTED (Cycle Formed)"
                );
            }

            System.out.println();
        }

        // Final MST
        System.out.println(
            "===== FINAL MINIMUM SPANNING TREE =====\n"
        );

        for (Edge e : mst) {

            System.out.println(
                e.src + " --- " +
                e.dest + " : " +
                e.weight
            );
        }

        System.out.println(
            "\nFinal MST Cost = " + totalCost
        );

        // MST Graph Representation
        System.out.println(
            "\n===== FINAL MST GRAPH =====\n"
        );

        System.out.println(
            "          DEL"
        );

        System.out.println(
            "           | 700"
        );

        System.out.println(
            "          BPL"
        );

        System.out.println(
            "         /   \\"
        );

        System.out.println(
            "   350 /      \\ 800"
        );

        System.out.println(
            "       NGP      MUM"
        );

        System.out.println(
            "        |"
        );

        System.out.println(
            "      500"
        );

        System.out.println(
            "        |"
        );

        System.out.println(
            "       HYD"
        );

        System.out.println(
            "        |"
        );

        System.out.println(
            "      600"
        );

        System.out.println(
            "        |"
        );

        System.out.println(
            "       CHN"
        );
    }
}
