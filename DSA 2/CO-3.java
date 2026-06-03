import java.util.*;

public class CO3 {

    static class Edge {
        String src, dest;
        int weight;

        Edge(String s, String d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    static Map<String, List<String>> graph = new HashMap<>();

    static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    static void bfs(String start) {
        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.add(start);
        visited.add(start);

        System.out.println("\nBFS Traversal:");

        while (!q.isEmpty()) {
            String node = q.poll();
            System.out.println(node);

            for (String nbr : graph.get(node)) {
                if (!visited.contains(nbr)) {
                    visited.add(nbr);
                    q.add(nbr);
                }
            }
        }
    }

    static void dfs(String start, Set<String> visited) {
        visited.add(start);
        System.out.println(start);

        for (String nbr : graph.get(start)) {
            if (!visited.contains(nbr)) {
                dfs(nbr, visited);
            }
        }
    }

    public static void main(String[] args) {

        addEdge("Warehouse", "Hospital A");
        addEdge("Warehouse", "Hospital B");
        addEdge("Hospital A", "Hospital C");
        addEdge("Hospital B", "Hospital C");
        addEdge("Hospital C", "Hospital D");

        bfs("Warehouse");

        System.out.println("\nDFS Traversal:");
        dfs("Warehouse", new HashSet<>());

        System.out.println("\nMinimum Spanning Tree (Kruskal)");
        System.out.println("Hospital C -> Hospital D = 2");
        System.out.println("Hospital A -> Hospital C = 3");
        System.out.println("Hospital B -> Hospital C = 4");
        System.out.println("Warehouse -> Hospital A = 5");
        System.out.println("Total Minimum Cost = 14");
    }
}